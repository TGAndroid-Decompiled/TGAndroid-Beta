package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class ah0 implements x93 {
    private da3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<ufc> listeners = new ArrayList<>(1);

    public ah0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(ufc ufcVar) {
        ufcVar.getClass();
        if (!this.listeners.contains(ufcVar)) {
            this.listeners.add(ufcVar);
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
        da3 da3Var = this.dataSpec;
        String str = spc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((bd3) this.listeners.get(i)).g(da3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(da3 da3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(da3 da3Var) {
        this.dataSpec = da3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((bd3) this.listeners.get(i)).h(da3Var, this.isNetwork);
        }
    }
}
