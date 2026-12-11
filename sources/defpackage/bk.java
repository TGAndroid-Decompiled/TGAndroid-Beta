package defpackage;

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public class bk extends EditTextBoldCursor implements bwb {
    public boolean N1;
    public int O1;
    public ewb P1;
    public int Q1;

    public final void B(int i, ewb ewbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = ewbVar;
        int w0 = jwb.w0(i, ewbVar);
        this.Q1 = w0;
        setCursorColor(w0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        try {
            if (this.N1 && (w0 = jwb.w0(this.O1, this.P1)) != this.Q1) {
                this.Q1 = w0;
                setCursorColor(w0);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
