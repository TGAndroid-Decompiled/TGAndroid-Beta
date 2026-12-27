package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class ma1 extends ha1 {
    public final ArrayList n;
    public final ua1 r;

    public ma1(ua1 ua1Var) {
        super(ua1Var, 2);
        this.r = ua1Var;
        this.n = new ArrayList();
    }

    @Override
    public final void F() {
        boolean z;
        super.F();
        ArrayList arrayList = this.n;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i < arrayList2.size()) {
                String path = ((na1) arrayList2.get(i)).d.a.getPath();
                if (((na1) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new t17(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = pp9Var.a;
        la1 la1Var = (la1) view;
        rxa rxaVar = (rxa) la1Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        aa1 aa1Var = ((na1) arrayList.get(i)).d;
        if (aa1Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(aa1Var);
        File file = aa1Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (aa1Var.h == 5) {
            name = qo6.M0(2131753894, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = qo6.s(lastModified / 1000, true);
        String name2 = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name2.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = name2.substring(lastIndexOf + 1);
        } else {
            str = null;
        }
        if (str != null) {
            str2 = str.toUpperCase();
        }
        rxaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            rxaVar.setPhoto(file.getPath());
        }
        vg0 imageView = rxaVar.getImageView();
        if (aa1Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(an.M(f));
        la1Var.d = z2;
        la1Var.c.setText(an.j0(aa1Var.c, false, false));
        la1Var.a.a(this.r.h.j.contains(aa1Var), z);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        la1 la1Var = new la1(this, viewGroup.getContext(), (byte) 0);
        la1Var.e = (byte) 2;
        la1Var.b.addView(new rxa(3, null, viewGroup.getContext()));
        return new pp9(la1Var);
    }
}
