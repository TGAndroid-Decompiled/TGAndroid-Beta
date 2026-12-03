package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class n81 extends i81 {
    public final ArrayList n;
    public final v81 r;

    public n81(v81 v81Var) {
        super(v81Var, 2);
        this.r = v81Var;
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
                String path = ((o81) arrayList2.get(i)).d.a.getPath();
                if (((o81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new ms6(0, path, 0, z, 0, 0));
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
        m81 m81Var = (m81) view;
        oka okaVar = (oka) m81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        b81 b81Var = ((o81) arrayList.get(i)).d;
        if (b81Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(b81Var);
        File file = b81Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (b81Var.h == 5) {
            name = qf6.M0(2131753926, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = qf6.s(lastModified / 1000, true);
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
        bf0 imageView = okaVar.getImageView();
        if (b81Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(pl.M(f));
        m81Var.d = z2;
        m81Var.c.setText(pl.j0(b81Var.c, false, false));
        m81Var.a.a(this.r.h.j.contains(b81Var), z);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        m81 m81Var = new m81(this, viewGroup.getContext(), (byte) 0);
        m81Var.e = (byte) 2;
        m81Var.b.addView(new oka(3, null, viewGroup.getContext()));
        return new pd9(m81Var);
    }
}
