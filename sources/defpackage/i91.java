package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class i91 extends d91 {
    public final ArrayList n;
    public final q91 r;

    public i91(q91 q91Var) {
        super(q91Var, 2);
        this.r = q91Var;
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
                String path = ((j91) arrayList2.get(i)).d.a.getPath();
                if (((j91) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new bw6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = ci9Var.a;
        h91 h91Var = (h91) view;
        cpa cpaVar = (cpa) h91Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        w81 w81Var = ((j91) arrayList.get(i)).d;
        if (w81Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(w81Var);
        File file = w81Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (w81Var.h == 5) {
            name = fj6.M0(2131753894, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = fj6.s(lastModified / 1000, true);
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
        cpaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            cpaVar.setPhoto(file.getPath());
        }
        cg0 imageView = cpaVar.getImageView();
        if (w81Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(nm.M(f));
        h91Var.d = z2;
        h91Var.c.setText(nm.j0(w81Var.c, false, false));
        h91Var.a.a(this.r.h.j.contains(w81Var), z);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        h91 h91Var = new h91(this, viewGroup.getContext(), (byte) 0);
        h91Var.e = (byte) 2;
        h91Var.b.addView(new cpa(3, null, viewGroup.getContext()));
        return new ci9(h91Var);
    }
}
