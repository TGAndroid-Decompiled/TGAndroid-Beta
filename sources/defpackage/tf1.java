package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class tf1 extends e {
    public sf1 a;
    public sf1 b;
    public t7 c;
    public iwb d;

    public final void Z() {
        String str;
        TLRPC.User f = njc.h(this.currentAccount).f();
        if (f != null && this.b.getText() != null && this.a.getText() != null) {
            String obj = this.a.getText().toString();
            String obj2 = this.b.getText().toString();
            String str2 = f.first_name;
            if (str2 == null || !str2.equals(obj) || (str = f.last_name) == null || !str.equals(obj2)) {
                TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                updateprofile.flags = 3;
                updateprofile.first_name = obj;
                f.first_name = obj;
                updateprofile.last_name = obj2;
                f.last_name = obj2;
                TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(njc.h(this.currentAccount).e()));
                if (X1 != null) {
                    X1.first_name = updateprofile.first_name;
                    X1.last_name = updateprofile.last_name;
                }
                njc.h(this.currentAccount).u(true);
                dv7.f(this.currentAccount).k(dv7.l0, new Object[0]);
                dv7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new wg2((byte) 0));
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        iwb iwbVar = this.d;
        lxb.l(this.actionBar, 3, nwb.f8, iwbVar);
        lxb.l(this.actionBar, 1, nwb.v8, iwbVar);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(kh6.M0(2131751222, null));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 18));
        this.c = this.actionBar.x().h(1, 2131231248, bm.M(56.0f), kh6.M0(2131751312, null));
        TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(njc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = njc.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new r8((byte) 22));
        sf1 sf1Var = new sf1(this, context, (byte) 0);
        this.a = sf1Var;
        sf1Var.setTextSize(1, 18.0f);
        sf1 sf1Var2 = this.a;
        int i3 = nwb.H6;
        lxb.D(sf1Var2, i3, iwbVar);
        sf1 sf1Var3 = this.a;
        int i4 = nwb.G6;
        lxb.X(sf1Var3, i4, iwbVar);
        this.a.setBackgroundDrawable(null);
        sf1 sf1Var4 = this.a;
        int i5 = nwb.k6;
        int i6 = nwb.l6;
        int i7 = nwb.p7;
        lxb.F(sf1Var4, i5, i6, i7, iwbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        sf1 sf1Var5 = this.a;
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        sf1Var5.setGravity(i);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(kh6.M0(2131750647, null));
        lxb.v(this.a, i4, iwbVar);
        this.a.setCursorSize(bm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, k1f.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final tf1 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
                byte b = r2;
                tf1 tf1Var = this.b;
                switch (b) {
                    case 0:
                        if (i8 != 5) {
                            return false;
                        }
                        tf1Var.b.requestFocus();
                        sf1 sf1Var6 = tf1Var.b;
                        sf1Var6.setSelection(sf1Var6.length());
                        return true;
                    default:
                        if (i8 != 6) {
                            return false;
                        }
                        tf1Var.c.performClick();
                        return true;
                }
            }
        });
        sf1 sf1Var6 = new sf1(this, context, (byte) 1);
        this.b = sf1Var6;
        sf1Var6.setTextSize(1, 18.0f);
        lxb.D(this.b, i3, iwbVar);
        lxb.X(this.b, i4, iwbVar);
        this.b.setBackgroundDrawable(null);
        lxb.F(this.b, i5, i6, i7, iwbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        sf1 sf1Var7 = this.b;
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        sf1Var7.setGravity(i2);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(kh6.M0(2131748767, null));
        lxb.v(this.b, i4, iwbVar);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, k1f.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final tf1 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
                byte b = r2;
                tf1 tf1Var = this.b;
                switch (b) {
                    case 0:
                        if (i8 != 5) {
                            return false;
                        }
                        tf1Var.b.requestFocus();
                        sf1 sf1Var62 = tf1Var.b;
                        sf1Var62.setSelection(sf1Var62.length());
                        return true;
                    default:
                        if (i8 != 6) {
                            return false;
                        }
                        tf1Var.c.performClick();
                        return true;
                }
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            sf1 sf1Var8 = this.a;
            sf1Var8.setSelection(sf1Var8.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override
    public final iwb getResourceProvider() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sf1 sf1Var = this.a;
        int i = nwb.k6;
        arrayList.add(new nxb(sf1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        sf1 sf1Var2 = this.a;
        int i2 = nwb.l6;
        arrayList.add(new nxb(sf1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        return arrayList;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!xi7.e1().getBoolean("view_animations", true)) {
            this.a.requestFocus();
            bm.H3(this.a);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            bm.g3(new ct0(this, (byte) 26), 100L);
        }
    }
}
