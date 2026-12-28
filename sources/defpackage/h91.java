package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class h91 extends c91 {
    public final ArrayList n;
    public final p91 r;

    public h91(p91 p91Var) {
        super(p91Var, 2);
        this.r = p91Var;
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
                String path = ((i91) arrayList2.get(i)).d.a.getPath();
                if (((i91) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new uu6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = kg9Var.a;
        g91 g91Var = (g91) view;
        hna hnaVar = (hna) g91Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        v81 v81Var = ((i91) arrayList.get(i)).d;
        if (v81Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(v81Var);
        File file = v81Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (v81Var.h == 5) {
            name = ki6.M0(2131753894, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = ki6.s(lastModified / 1000, true);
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
        hnaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            hnaVar.setPhoto(file.getPath());
        }
        cg0 imageView = hnaVar.getImageView();
        if (v81Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(nm.M(f));
        g91Var.d = z2;
        g91Var.c.setText(nm.j0(v81Var.c, false, false));
        g91Var.a.a(this.r.h.j.contains(v81Var), z);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        g91 g91Var = new g91(this, viewGroup.getContext(), (byte) 0);
        g91Var.e = (byte) 2;
        g91Var.b.addView(new hna(3, null, viewGroup.getContext()));
        return new kg9(g91Var);
    }
}
