package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class ah0 implements ca3 {
    private ia3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<ddc> listeners = new ArrayList<>(1);

    public ah0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(ddc ddcVar) {
        ddcVar.getClass();
        if (!this.listeners.contains(ddcVar)) {
            this.listeners.add(ddcVar);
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
        ia3 ia3Var = this.dataSpec;
        String str = pmc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((gd3) this.listeners.get(i)).g(ia3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(ia3 ia3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(ia3 ia3Var) {
        this.dataSpec = ia3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((gd3) this.listeners.get(i)).h(ia3Var, this.isNetwork);
        }
    }
}
