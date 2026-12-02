package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class m81 extends h81 {
    public final ArrayList n;
    public final u81 r;

    public m81(u81 u81Var) {
        super(u81Var, 2);
        this.r = u81Var;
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
                String path = ((n81) arrayList2.get(i)).d.a.getPath();
                if (((n81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new ls6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = pd9Var.a;
        l81 l81Var = (l81) view;
        oka okaVar = (oka) l81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        a81 a81Var = ((n81) arrayList.get(i)).d;
        if (a81Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(a81Var);
        File file = a81Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (a81Var.h == 5) {
            name = pf6.M0(2131753926, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = pf6.s(lastModified / 1000, true);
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
        okaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            okaVar.setPhoto(file.getPath());
        }
        af0 imageView = okaVar.getImageView();
        if (a81Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(ol.M(f));
        l81Var.d = z2;
        l81Var.c.setText(ol.j0(a81Var.c, false, false));
        l81Var.a.a(this.r.h.j.contains(a81Var), z);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        l81 l81Var = new l81(this, viewGroup.getContext(), (byte) 0);
        l81Var.e = (byte) 2;
        l81Var.b.addView(new oka(3, null, viewGroup.getContext()));
        return new pd9(l81Var);
    }
}
