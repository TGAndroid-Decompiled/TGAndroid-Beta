package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class mi0 implements mc3 {
    private sc3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<snc> listeners = new ArrayList<>(1);

    public mi0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(snc sncVar) {
        sncVar.getClass();
        if (!this.listeners.contains(sncVar)) {
            this.listeners.add(sncVar);
            this.listenerCount++;
        }
    }

    public final void bytesTransferred(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi0.bytesTransferred(int):void");
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        sc3 sc3Var = this.dataSpec;
        String str = ayc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((yf3) this.listeners.get(i)).g(sc3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(sc3 sc3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(sc3 sc3Var) {
        this.dataSpec = sc3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((yf3) this.listeners.get(i)).h(sc3Var, this.isNetwork);
        }
    }
}
