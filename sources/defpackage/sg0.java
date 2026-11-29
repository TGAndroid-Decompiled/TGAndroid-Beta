package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class sg0 implements p83 {
    private v83 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<w5c> listeners = new ArrayList<>(1);

    public sg0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(w5c w5cVar) {
        w5cVar.getClass();
        if (!this.listeners.contains(w5cVar)) {
            this.listeners.add(w5cVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        v83 v83Var = this.dataSpec;
        String str = ifc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((tb3) this.listeners.get(i)).g(v83Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(v83 v83Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(v83 v83Var) {
        this.dataSpec = v83Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((tb3) this.listeners.get(i)).h(v83Var, this.isNetwork);
        }
    }
}
