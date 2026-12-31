package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class kh0 implements t73 {
    private z73 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<l9f> listeners = new ArrayList<>(1);

    public kh0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(l9f l9fVar) {
        l9fVar.getClass();
        if (!this.listeners.contains(l9fVar)) {
            this.listeners.add(l9fVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        z73 z73Var = this.dataSpec;
        String str = pjf.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((fb3) this.listeners.get(i)).g(z73Var, this.isNetwork);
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
            ((fb3) this.listeners.get(i)).h(z73Var, this.isNetwork);
        }
    }
}
