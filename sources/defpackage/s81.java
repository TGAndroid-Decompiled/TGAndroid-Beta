package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class s81 extends n81 {
    public final ArrayList n;
    public final a91 r;

    public s81(a91 a91Var) {
        super(a91Var, 2);
        this.r = a91Var;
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
                String path = ((t81) arrayList2.get(i)).d.a.getPath();
                if (((t81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new ct6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = ef9Var.a;
        r81 r81Var = (r81) view;
        hma hmaVar = (hma) r81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        g81 g81Var = ((t81) arrayList.get(i)).d;
        if (g81Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(g81Var);
        File file = g81Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (g81Var.h == 5) {
            name = fg6.M0(2131753926, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = fg6.s(lastModified / 1000, true);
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
        hmaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            hmaVar.setPhoto(file.getPath());
        }
        gf0 imageView = hmaVar.getImageView();
        if (g81Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(ul.M(f));
        r81Var.d = z2;
        r81Var.c.setText(ul.j0(g81Var.c, false, false));
        r81Var.a.a(this.r.h.j.contains(g81Var), z);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        r81 r81Var = new r81(this, viewGroup.getContext(), (byte) 0);
        r81Var.e = (byte) 2;
        r81Var.b.addView(new hma(3, null, viewGroup.getContext()));
        return new ef9(r81Var);
    }
}
