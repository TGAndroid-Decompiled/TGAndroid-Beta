package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class ah0 implements q93 {
    private w93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<hbc> listeners = new ArrayList<>(1);

    public ah0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(hbc hbcVar) {
        hbcVar.getClass();
        if (!this.listeners.contains(hbcVar)) {
            this.listeners.add(hbcVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        w93 w93Var = this.dataSpec;
        String str = wkc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((uc3) this.listeners.get(i)).g(w93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(w93 w93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(w93 w93Var) {
        this.dataSpec = w93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((uc3) this.listeners.get(i)).h(w93Var, this.isNetwork);
        }
    }
}
