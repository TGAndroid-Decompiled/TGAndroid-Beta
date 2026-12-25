package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class qa1 extends la1 {
    public final ArrayList n;
    public final ya1 r;

    public qa1(ya1 ya1Var) {
        super(ya1Var, 2);
        this.r = ya1Var;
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
                String path = ((ra1) arrayList2.get(i)).d.a.getPath();
                if (((ra1) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new l17(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = vo9Var.a;
        pa1 pa1Var = (pa1) view;
        zwa zwaVar = (zwa) pa1Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        ea1 ea1Var = ((ra1) arrayList.get(i)).d;
        if (ea1Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(ea1Var);
        File file = ea1Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (ea1Var.h == 5) {
            name = uo6.M0(2131753894, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = uo6.s(lastModified / 1000, true);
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
        zwaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            zwaVar.setPhoto(file.getPath());
        }
        yg0 imageView = zwaVar.getImageView();
        if (ea1Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(cn.M(f));
        pa1Var.d = z2;
        pa1Var.c.setText(cn.j0(ea1Var.c, false, false));
        pa1Var.a.a(this.r.h.j.contains(ea1Var), z);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        pa1 pa1Var = new pa1(this, viewGroup.getContext(), (byte) 0);
        pa1Var.e = (byte) 2;
        pa1Var.b.addView(new zwa(3, null, viewGroup.getContext()));
        return new vo9(pa1Var);
    }
}
