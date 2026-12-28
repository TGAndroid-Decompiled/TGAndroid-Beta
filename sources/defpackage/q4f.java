package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public abstract class q4f extends e {
    public xa a;
    public au0 b;
    public int c;
    public int d;

    public q4f() {
        super(null);
        this.c = -1;
    }

    @Override
    public View createView(Context context) {
        uv8 uv8Var = new uv8(this, (byte) 29);
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.setBackButtonDrawable(new ff0(false));
            this.simpleActionBar.setTitle(i0());
            this.simpleActionBar.setActionBarMenuOnItemClick(uv8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new ff0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(i0());
            this.actionBar.setActionBarMenuOnItemClick(uv8Var);
        }
        this.b = new au0(context, null, (byte) 4);
        if (!useSimpleActionBar()) {
            cke.h(aje.U6, null, this.b);
        }
        xa xaVar = new xa(this, this, new o7b(this, (byte) 11), new p4f(this), new p4f(this), (byte) 5);
        this.a = xaVar;
        this.b.addView(xaVar, nqh.c(-1.0f, -1));
        au0 au0Var = this.b;
        this.fragmentView = au0Var;
        return au0Var;
    }

    public void h0(ArrayList arrayList, o4f o4fVar) {
        arrayList.add(d3f.v("Contacts and chats"));
        arrayList.add(d3f.e(1, ki6.M0(2131751552, null)));
        arrayList.add(d3f.e(2, ki6.M0(2131751546, null)));
        arrayList.add(d3f.e(3, ki6.M0(2131751545, null)));
        arrayList.add(d3f.e(4, ki6.M0(2131751544, null)));
        arrayList.add(d3f.e(5, ki6.M0(2131751547, null)));
        arrayList.add(d3f.E(null));
        arrayList.add(d3f.v("Data"));
        arrayList.add(d3f.e(8, ki6.M0(2131751566, null)));
        arrayList.add(d3f.e(45, "Forget all hints"));
        arrayList.add(d3f.e(35, "Reload app config"));
        boolean z = y21.a;
        arrayList.add(d3f.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(d3f.E(null));
        arrayList.add(d3f.v("App"));
        a.t();
        a.m();
        arrayList.add(d3f.e(10, ki6.M0(2131751567, null)));
        arrayList.add(d3f.e(37, "Make Memory Dump"));
        arrayList.add(d3f.E(null));
        arrayList.add(d3f.v(ki6.M0(2131745039, null)));
        arrayList.add(d3f.e(51, ki6.M0(2131745546, null)));
        arrayList.add(d3f.e(52, ki6.M0(2131753872, null)));
        arrayList.add(d3f.e(53, ki6.M0(2131748972, null)));
        arrayList.add(d3f.E(null));
        arrayList.add(d3f.v("Interface"));
        nm.T1();
        if (Build.VERSION.SDK_INT >= 28) {
            d3f i = d3f.i(34, ki6.M0(2131751543, null));
            i.N(fna.R0);
            arrayList.add(i);
        }
        d3f i2 = d3f.i(36, "Force Forum Tabs");
        i2.N(fna.m);
        arrayList.add(i2);
        d3f i3 = d3f.i(39, "Frame metrics");
        i3.N(fna.n);
        arrayList.add(i3);
        arrayList.add(d3f.E(null));
        arrayList.add(d3f.v("Camera and media"));
        d3f i4 = d3f.i(7, ki6.M0(2131751555, null));
        i4.N(fna.t0);
        arrayList.add(i4);
        d3f i5 = d3f.i(23, ki6.M0(2131751557, null));
        i5.N(pv3.g0(getParentActivity()));
        arrayList.add(i5);
        d3f i6 = d3f.i(24, "SurfaceView in stories");
        i6.N(fna.W);
        arrayList.add(i6);
        d3f i7 = d3f.i(33, "Video qualities debug");
        i7.N(fna.N0);
        arrayList.add(i7);
        arrayList.add(d3f.E(null));
        arrayList.add(d3f.v("Calls"));
        arrayList.add(d3f.e(9, ki6.M0(2131751568, null)));
        arrayList.add(d3f.E(null));
        arrayList.add(d3f.v("WebView"));
        arrayList.add(d3f.e(15, ki6.M0(2131751564, null)));
        d3f i8 = d3f.i(16, ki6.M0(2131751553, null));
        i8.N(fna.F0);
        arrayList.add(i8);
        d3f i9 = d3f.i(32, "Adaptive browser colors");
        i9.N(fna.q0);
        arrayList.add(i9);
        d3f i10 = d3f.i(26, "Invoice Payment");
        i10.N(fna.Y);
        arrayList.add(i10);
        arrayList.add(d3f.E(null));
    }

    public CharSequence i0() {
        return ki6.M0(2131742285, null);
    }

    public boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public void j0(d3f d3fVar, View view) {
    }
}
