package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class srd implements ri9 {
    public final byte a = 1;
    public final sud b;
    public final String c;
    public final ui9 d;

    public srd(sud sudVar, ui9 ui9Var, String str) {
        this.b = sudVar;
        this.d = ui9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        ui9 ui9Var = this.d;
        String str = this.c;
        sud sudVar = this.b;
        bxf bxfVar = (bxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (sudVar.G != 1) {
                    z = true;
                }
                j7f.j("Not active connection", z);
                if (ui9Var != null) {
                    qmd qmdVar = (qmd) bxfVar.k();
                    Parcel R = qmdVar.R();
                    R.writeString(str);
                    qmdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (sudVar.G != 1) {
                    z = true;
                }
                j7f.j("Not active connection", z);
                qmd qmdVar2 = (qmd) bxfVar.k();
                Parcel R2 = qmdVar2.R();
                R2.writeString(str);
                qmdVar2.W(R2, 12);
                if (ui9Var != null) {
                    qmd qmdVar3 = (qmd) bxfVar.k();
                    Parcel R3 = qmdVar3.R();
                    R3.writeString(str);
                    qmdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public srd(sud sudVar, String str, ui9 ui9Var) {
        this.b = sudVar;
        this.c = str;
        this.d = ui9Var;
    }
}
