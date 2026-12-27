package defpackage;

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public class cl extends EditTextBoldCursor implements hrd {
    public boolean Q1;
    public int R1;
    public krd S1;
    public int T1;

    public final void B(int i, krd krdVar) {
        this.Q1 = true;
        this.R1 = i;
        this.S1 = krdVar;
        int u0 = ord.u0(i, krdVar);
        this.T1 = u0;
        setCursorColor(u0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        if (this.Q1) {
            hashSet.add(Integer.valueOf(this.R1));
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (this.Q1 && (u0 = ord.u0(this.R1, this.S1)) != this.T1) {
                this.T1 = u0;
                setCursorColor(u0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
