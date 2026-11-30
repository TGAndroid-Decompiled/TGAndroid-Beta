package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class sf0 implements q73 {
    private w73 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<m5c> listeners = new ArrayList<>(1);

    public sf0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(m5c m5cVar) {
        m5cVar.getClass();
        if (!this.listeners.contains(m5cVar)) {
            this.listeners.add(m5cVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        w73 w73Var = this.dataSpec;
        String str = xec.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((ua3) this.listeners.get(i)).g(w73Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(w73 w73Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(w73 w73Var) {
        this.dataSpec = w73Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((ua3) this.listeners.get(i)).h(w73Var, this.isNetwork);
        }
    }
}
