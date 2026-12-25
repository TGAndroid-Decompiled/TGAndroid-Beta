package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public abstract class mi0 implements kc3 {
    private qc3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<kmc> listeners = new ArrayList<>(1);

    public mi0(boolean z) {
        this.isNetwork = z;
    }

    @Override
    public final void addTransferListener(kmc kmcVar) {
        kmcVar.getClass();
        if (!this.listeners.contains(kmcVar)) {
            this.listeners.add(kmcVar);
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
        qc3 qc3Var = this.dataSpec;
        String str = swc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((wf3) this.listeners.get(i)).g(qc3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(qc3 qc3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(qc3 qc3Var) {
        this.dataSpec = qc3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((wf3) this.listeners.get(i)).h(qc3Var, this.isNetwork);
        }
    }
}
