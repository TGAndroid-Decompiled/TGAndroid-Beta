package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class sa1 extends na1 {
    public final ArrayList n;
    public final ab1 r;

    public sa1(ab1 ab1Var) {
        super(ab1Var, 2);
        this.r = ab1Var;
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
                String path = ((ta1) arrayList2.get(i)).d.a.getPath();
                if (((ta1) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new a27(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = vp9Var.a;
        ra1 ra1Var = (ra1) view;
        aya ayaVar = (aya) ra1Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        ga1 ga1Var = ((ta1) arrayList.get(i)).d;
        if (ga1Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(ga1Var);
        File file = ga1Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (ga1Var.h == 5) {
            name = xo6.M0(2131753894, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = xo6.s(lastModified / 1000, true);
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
        ayaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            ayaVar.setPhoto(file.getPath());
        }
        yg0 imageView = ayaVar.getImageView();
        if (ga1Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(cn.M(f));
        ra1Var.d = z2;
        ra1Var.c.setText(cn.j0(ga1Var.c, false, false));
        ra1Var.a.a(this.r.h.j.contains(ga1Var), z);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        ra1 ra1Var = new ra1(this, viewGroup.getContext(), (byte) 0);
        ra1Var.e = (byte) 2;
        ra1Var.b.addView(new aya(3, null, viewGroup.getContext()));
        return new vp9(ra1Var);
    }
}
