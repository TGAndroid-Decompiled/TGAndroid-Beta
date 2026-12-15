package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class b91 extends v81 {
    public final ArrayList n;
    public final j91 r;

    public b91(j91 j91Var) {
        super(j91Var, 2);
        this.r = j91Var;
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
                String path = ((c91) arrayList2.get(i)).d.a.getPath();
                if (((c91) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new tu6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = eh9Var.a;
        a91 a91Var = (a91) view;
        ioa ioaVar = (ioa) a91Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        o81 o81Var = ((c91) arrayList.get(i)).d;
        if (o81Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(o81Var);
        File file = o81Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (o81Var.h == 5) {
            name = hi6.M0(2131753926, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = hi6.s(lastModified / 1000, true);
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
        ioaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            ioaVar.setPhoto(file.getPath());
        }
        mf0 imageView = ioaVar.getImageView();
        if (o81Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(bm.M(f));
        a91Var.d = z2;
        a91Var.c.setText(bm.j0(o81Var.c, false, false));
        a91Var.a.a(this.r.h.j.contains(o81Var), z);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        a91 a91Var = new a91(this, viewGroup.getContext(), (byte) 0);
        a91Var.e = (byte) 2;
        a91Var.b.addView(new ioa(3, null, viewGroup.getContext()));
        return new eh9(a91Var);
    }
}
