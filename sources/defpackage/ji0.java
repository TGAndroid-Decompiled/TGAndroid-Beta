package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class ji0 implements ec3 {
    private kc3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<w6e> listeners = new ArrayList<>(1);

    public ji0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(w6e w6eVar) {
        w6eVar.getClass();
        if (!this.listeners.contains(w6eVar)) {
            this.listeners.add(w6eVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        kc3 kc3Var = this.dataSpec;
        String str = ghe.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((qf3) this.listeners.get(i)).g(kc3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(kc3 kc3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(kc3 kc3Var) {
        this.dataSpec = kc3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((qf3) this.listeners.get(i)).h(kc3Var, this.isNetwork);
        }
    }
}
