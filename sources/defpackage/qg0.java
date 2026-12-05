package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class qg0 implements g93 {
    private m93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<hac> listeners = new ArrayList<>(1);

    public qg0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(hac hacVar) {
        hacVar.getClass();
        if (!this.listeners.contains(hacVar)) {
            this.listeners.add(hacVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        m93 m93Var = this.dataSpec;
        String str = wjc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((kc3) this.listeners.get(i)).g(m93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(m93 m93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(m93 m93Var) {
        this.dataSpec = m93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((kc3) this.listeners.get(i)).h(m93Var, this.isNetwork);
        }
    }
}
