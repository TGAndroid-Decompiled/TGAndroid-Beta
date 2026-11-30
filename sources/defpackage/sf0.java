package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class sf0 implements t73 {
    private z73 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<t6c> listeners = new ArrayList<>(1);

    public sf0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(t6c t6cVar) {
        t6cVar.getClass();
        if (!this.listeners.contains(t6cVar)) {
            this.listeners.add(t6cVar);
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
        z73 z73Var = this.dataSpec;
        String str = egc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((xa3) this.listeners.get(i)).g(z73Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(z73 z73Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(z73 z73Var) {
        this.dataSpec = z73Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((xa3) this.listeners.get(i)).h(z73Var, this.isNetwork);
        }
    }
}
