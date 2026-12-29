package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public abstract class i8f extends e {
    public xa a;
    public au0 b;
    public int c;
    public int d;

    public i8f() {
        super(null);
        this.c = -1;
    }

    @Override
    public View createView(Context context) {
        h8f h8fVar = new h8f(this, (byte) 0);
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setBackButtonDrawable(new ff0(false));
            this.simpleActionBar.setTitle(i0());
            this.simpleActionBar.setActionBarMenuOnItemClick(h8fVar);
        } else {
            this.actionBar.setBackButtonDrawable(new ff0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(i0());
            this.actionBar.setActionBarMenuOnItemClick(h8fVar);
        }
        this.b = new au0(context, null, (byte) 4);
        if (!useSimpleActionBar()) {
            ane.h(yle.U6, null, this.b);
        }
        xa xaVar = new xa(this, this, new h9b(this, (byte) 11), new g8f(this), new g8f(this), (byte) 5);
        this.a = xaVar;
        this.b.addView(xaVar, euh.c(-1.0f, -1));
        au0 au0Var = this.b;
        this.fragmentView = au0Var;
        return au0Var;
    }

    public void h0(ArrayList arrayList, f8f f8fVar) {
        arrayList.add(v6f.v("Contacts and chats"));
        arrayList.add(v6f.e(1, fj6.M0(2131751552, null)));
        arrayList.add(v6f.e(2, fj6.M0(2131751546, null)));
        arrayList.add(v6f.e(3, fj6.M0(2131751545, null)));
        arrayList.add(v6f.e(4, fj6.M0(2131751544, null)));
        arrayList.add(v6f.e(5, fj6.M0(2131751547, null)));
        arrayList.add(v6f.E(null));
        arrayList.add(v6f.v("Data"));
        arrayList.add(v6f.e(8, fj6.M0(2131751566, null)));
        arrayList.add(v6f.e(45, "Forget all hints"));
        arrayList.add(v6f.e(35, "Reload app config"));
        boolean z = z21.a;
        arrayList.add(v6f.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(v6f.E(null));
        arrayList.add(v6f.v("App"));
        a.t();
        a.m();
        arrayList.add(v6f.e(10, fj6.M0(2131751567, null)));
        arrayList.add(v6f.e(37, "Make Memory Dump"));
        arrayList.add(v6f.E(null));
        arrayList.add(v6f.v(fj6.M0(2131745006, null)));
        arrayList.add(v6f.e(51, fj6.M0(2131745513, null)));
        arrayList.add(v6f.e(52, fj6.M0(2131753872, null)));
        arrayList.add(v6f.e(53, fj6.M0(2131748972, null)));
        arrayList.add(v6f.e(54, "Offline map"));
        arrayList.add(v6f.E(null));
        arrayList.add(v6f.v("Interface"));
        nm.T1();
        if (Build.VERSION.SDK_INT >= 28) {
            v6f i = v6f.i(34, fj6.M0(2131751543, null));
            i.N(apa.R0);
            arrayList.add(i);
        }
        v6f i2 = v6f.i(36, "Force Forum Tabs");
        i2.N(apa.m);
        arrayList.add(i2);
        v6f i3 = v6f.i(39, "Frame metrics");
        i3.N(apa.n);
        arrayList.add(i3);
        arrayList.add(v6f.E(null));
        arrayList.add(v6f.v("Camera and media"));
        v6f i4 = v6f.i(7, fj6.M0(2131751555, null));
        i4.N(apa.t0);
        arrayList.add(i4);
        v6f i5 = v6f.i(23, fj6.M0(2131751557, null));
        i5.N(qv3.g0(getParentActivity()));
        arrayList.add(i5);
        v6f i6 = v6f.i(24, "SurfaceView in stories");
        i6.N(apa.W);
        arrayList.add(i6);
        v6f i7 = v6f.i(33, "Video qualities debug");
        i7.N(apa.N0);
        arrayList.add(i7);
        arrayList.add(v6f.E(null));
        arrayList.add(v6f.v("Calls"));
        arrayList.add(v6f.e(9, fj6.M0(2131751568, null)));
        arrayList.add(v6f.E(null));
        arrayList.add(v6f.v("WebView"));
        arrayList.add(v6f.e(15, fj6.M0(2131751564, null)));
        v6f i8 = v6f.i(16, fj6.M0(2131751553, null));
        i8.N(apa.F0);
        arrayList.add(i8);
        v6f i9 = v6f.i(32, "Adaptive browser colors");
        i9.N(apa.q0);
        arrayList.add(i9);
        v6f i10 = v6f.i(26, "Invoice Payment");
        i10.N(apa.Y);
        arrayList.add(i10);
        arrayList.add(v6f.E(null));
    }

    public CharSequence i0() {
        return fj6.M0(2131742250, null);
    }

    public boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public void j0(v6f v6fVar, View view) {
    }
}
