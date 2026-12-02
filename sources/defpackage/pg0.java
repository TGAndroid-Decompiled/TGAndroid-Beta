package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class pg0 implements g93 {
    private m93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<t8c> listeners = new ArrayList<>(1);

    public pg0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(t8c t8cVar) {
        t8cVar.getClass();
        if (!this.listeners.contains(t8cVar)) {
            this.listeners.add(t8cVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        m93 m93Var = this.dataSpec;
        String str = hic.a;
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
