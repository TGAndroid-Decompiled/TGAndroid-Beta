package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class lh0 implements ib3 {
    private ob3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<olc> listeners = new ArrayList<>(1);

    public lh0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(olc olcVar) {
        olcVar.getClass();
        if (!this.listeners.contains(olcVar)) {
            this.listeners.add(olcVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        ob3 ob3Var = this.dataSpec;
        String str = ovc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((ve3) this.listeners.get(i)).g(ob3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(ob3 ob3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(ob3 ob3Var) {
        this.dataSpec = ob3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((ve3) this.listeners.get(i)).h(ob3Var, this.isNetwork);
        }
    }
}
