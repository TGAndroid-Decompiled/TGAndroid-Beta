package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class p81 extends j81 {
    public final ArrayList n;
    public final x81 r;

    public p81(x81 x81Var) {
        super(x81Var, 2);
        this.r = x81Var;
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
                String path = ((q81) arrayList2.get(i)).d.a.getPath();
                if (((q81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new lq6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = xa9Var.a;
        o81 o81Var = (o81) view;
        tha thaVar = (tha) o81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        c81 c81Var = ((q81) arrayList.get(i)).d;
        if (c81Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(c81Var);
        File file = c81Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (c81Var.h == 5) {
            name = nd6.M0(2131753902, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = nd6.s(lastModified / 1000, true);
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
        thaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            thaVar.setPhoto(file.getPath());
        }
        df0 imageView = thaVar.getImageView();
        if (c81Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(hm.L(f));
        o81Var.d = z2;
        o81Var.c.setText(hm.i0(c81Var.c, false, false));
        o81Var.a.a(this.r.h.j.contains(c81Var), z);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        o81 o81Var = new o81(this, viewGroup.getContext(), (byte) 0);
        o81Var.e = (byte) 2;
        o81Var.b.addView(new tha(3, null, viewGroup.getContext()));
        return new xa9(o81Var);
    }
}
