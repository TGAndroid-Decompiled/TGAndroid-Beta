package defpackage;

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public class ck extends EditTextBoldCursor implements vxb {
    public boolean N1;
    public int O1;
    public yxb P1;
    public int Q1;

    public final void B(int i, yxb yxbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = yxbVar;
        int u0 = cyb.u0(i, yxbVar);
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
            if (this.N1 && (u0 = cyb.u0(this.O1, this.P1)) != this.Q1) {
                this.Q1 = u0;
                setCursorColor(u0);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
