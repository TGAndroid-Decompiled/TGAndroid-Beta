package defpackage;

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public class ck extends EditTextBoldCursor implements oxb {
    public boolean N1;
    public int O1;
    public rxb P1;
    public int Q1;

    public final void B(int i, rxb rxbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = rxbVar;
        int u0 = vxb.u0(i, rxbVar);
        this.Q1 = u0;
        setCursorColor(u0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (this.N1 && (u0 = vxb.u0(this.O1, this.P1)) != this.Q1) {
                this.Q1 = u0;
                setCursorColor(u0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
