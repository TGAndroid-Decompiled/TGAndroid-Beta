package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class vg0 implements l93 {
    private r93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<nac> listeners = new ArrayList<>(1);

    public vg0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(nac nacVar) {
        nacVar.getClass();
        if (!this.listeners.contains(nacVar)) {
            this.listeners.add(nacVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        r93 r93Var = this.dataSpec;
        String str = dkc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((pc3) this.listeners.get(i)).g(r93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(r93 r93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(r93 r93Var) {
        this.dataSpec = r93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((pc3) this.listeners.get(i)).h(r93Var, this.isNetwork);
        }
    }
}
