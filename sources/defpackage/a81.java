package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class a81 extends v71 {
    public final ArrayList n;
    public final i81 r;

    public a81(i81 i81Var) {
        super(i81Var, 2);
        this.r = i81Var;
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
                String path = ((b81) arrayList2.get(i)).d.a.getPath();
                if (((b81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new rr6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = zc9Var.a;
        z71 z71Var = (z71) view;
        yja yjaVar = (yja) z71Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        o71 o71Var = ((b81) arrayList.get(i)).d;
        if (o71Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(o71Var);
        File file = o71Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (o71Var.h == 5) {
            name = ue6.M0(2131753926, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = ue6.s(lastModified / 1000, true);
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
        yjaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            yjaVar.setPhoto(file.getPath());
        }
        ne0 imageView = yjaVar.getImageView();
        if (o71Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(gl.M(f));
        z71Var.d = z2;
        z71Var.c.setText(gl.j0(o71Var.c, false, false));
        z71Var.a.a(this.r.h.j.contains(o71Var), z);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        z71 z71Var = new z71(this, viewGroup.getContext(), (byte) 0);
        z71Var.e = (byte) 2;
        z71Var.b.addView(new yja(3, null, viewGroup.getContext()));
        return new zc9(z71Var);
    }
}
