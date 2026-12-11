package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class ah0 implements o93 {
    private u93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<bbc> listeners = new ArrayList<>(1);

    public ah0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(bbc bbcVar) {
        bbcVar.getClass();
        if (!this.listeners.contains(bbcVar)) {
            this.listeners.add(bbcVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        u93 u93Var = this.dataSpec;
        String str = nkc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((sc3) this.listeners.get(i)).g(u93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(u93 u93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(u93 u93Var) {
        this.dataSpec = u93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((sc3) this.listeners.get(i)).h(u93Var, this.isNetwork);
        }
    }
}
