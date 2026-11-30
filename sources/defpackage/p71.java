package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class p71 extends k71 {
    public final ArrayList n;
    public final x71 r;

    public p71(x71 x71Var) {
        super(x71Var, 2);
        this.r = x71Var;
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
                String path = ((q71) arrayList2.get(i)).d.a.getPath();
                if (((q71) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new rp6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = na9Var.a;
        o71 o71Var = (o71) view;
        mha mhaVar = (mha) o71Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        d71 d71Var = ((q71) arrayList.get(i)).d;
        if (d71Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(d71Var);
        File file = d71Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (d71Var.h == 5) {
            name = sc6.M0(2131753926, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = sc6.s(lastModified / 1000, true);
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
        mhaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            mhaVar.setPhoto(file.getPath());
        }
        de0 imageView = mhaVar.getImageView();
        if (d71Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(gl.M(f));
        o71Var.d = z2;
        o71Var.c.setText(gl.j0(d71Var.c, false, false));
        o71Var.a.a(this.r.h.j.contains(d71Var), z);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        o71 o71Var = new o71(this, viewGroup.getContext(), (byte) 0);
        o71Var.e = (byte) 2;
        o71Var.b.addView(new mha(3, null, viewGroup.getContext()));
        return new na9(o71Var);
    }
}
