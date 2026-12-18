package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class s91 extends m91 {
    public final ArrayList n;
    public final aa1 r;

    public s91(aa1 aa1Var) {
        super(aa1Var, 2);
        this.r = aa1Var;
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
                String path = ((t91) arrayList2.get(i)).d.a.getPath();
                if (((t91) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new p07(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = co9Var.a;
        r91 r91Var = (r91) view;
        jwa jwaVar = (jwa) r91Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        f91 f91Var = ((t91) arrayList.get(i)).d;
        if (f91Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(f91Var);
        File file = f91Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (f91Var.h == 5) {
            name = on6.M0(2131753926, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = on6.s(lastModified / 1000, true);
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
        jwaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            jwaVar.setPhoto(file.getPath());
        }
        xf0 imageView = jwaVar.getImageView();
        if (f91Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(cm.M(f));
        r91Var.d = z2;
        r91Var.c.setText(cm.j0(f91Var.c, false, false));
        r91Var.a.a(this.r.h.j.contains(f91Var), z);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        r91 r91Var = new r91(this, viewGroup.getContext(), (byte) 0);
        r91Var.e = (byte) 2;
        r91Var.b.addView(new jwa(3, null, viewGroup.getContext()));
        return new co9(r91Var);
    }
}
