package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class qh0 implements h93 {
    private n93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<yxe> listeners = new ArrayList<>(1);

    public qh0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(yxe yxeVar) {
        yxeVar.getClass();
        if (!this.listeners.contains(yxeVar)) {
            this.listeners.add(yxeVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        n93 n93Var = this.dataSpec;
        String str = t7f.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((tc3) this.listeners.get(i)).g(n93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(n93 n93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(n93 n93Var) {
        this.dataSpec = n93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((tc3) this.listeners.get(i)).h(n93Var, this.isNetwork);
        }
    }
}
