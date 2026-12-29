package defpackage;

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public class pk extends EditTextBoldCursor implements rle {
    public boolean Q1;
    public int R1;
    public ule S1;
    public int T1;

    public final void B(int i, ule uleVar) {
        this.Q1 = true;
        this.R1 = i;
        this.S1 = uleVar;
        int u0 = yle.u0(i, uleVar);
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
            if (this.Q1 && (u0 = yle.u0(this.R1, this.S1)) != this.T1) {
                this.T1 = u0;
                setCursorColor(u0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
