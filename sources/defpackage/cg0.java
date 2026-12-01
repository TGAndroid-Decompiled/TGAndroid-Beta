package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class cg0 implements n83 {
    private t83 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<v7c> listeners = new ArrayList<>(1);

    public cg0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(v7c v7cVar) {
        v7cVar.getClass();
        if (!this.listeners.contains(v7cVar)) {
            this.listeners.add(v7cVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        t83 t83Var = this.dataSpec;
        String str = ghc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((rb3) this.listeners.get(i)).g(t83Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(t83 t83Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(t83 t83Var) {
        this.dataSpec = t83Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((rb3) this.listeners.get(i)).h(t83Var, this.isNetwork);
        }
    }
}
