package defpackage;

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public class pj extends EditTextBoldCursor implements otb {
    public boolean N1;
    public int O1;
    public rtb P1;
    public int Q1;

    public final void B(int i, rtb rtbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = rtbVar;
        int v0 = wtb.v0(i, rtbVar);
        this.Q1 = v0;
        setCursorColor(v0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            if (this.N1 && (v0 = wtb.v0(this.O1, this.P1)) != this.Q1) {
                this.Q1 = v0;
                setCursorColor(v0);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
