package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class qh0 implements i93 {
    private o93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<b1f> listeners = new ArrayList<>(1);

    public qh0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(b1f b1fVar) {
        b1fVar.getClass();
        if (!this.listeners.contains(b1fVar)) {
            this.listeners.add(b1fVar);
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
        o93 o93Var = this.dataSpec;
        String str = lbf.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((uc3) this.listeners.get(i)).g(o93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(o93 o93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(o93 o93Var) {
        this.dataSpec = o93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((uc3) this.listeners.get(i)).h(o93Var, this.isNetwork);
        }
    }
}
