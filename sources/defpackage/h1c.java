package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h1c extends e implements ov7 {
    public String E;
    public apb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final dyb J;
    public final cyb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public ovb d;
    public ovb e;
    public d1c f;
    public wwb h;
    public ovb n;
    public de r;
    public wl5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public h1c(dyb dybVar, cyb cybVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = dybVar;
        this.K = cybVar;
        if (cybVar != null) {
            tL_theme = cybVar.r;
        } else {
            tL_theme = dybVar.G;
        }
        this.L = tL_theme;
        if (cybVar != null) {
            i = cybVar.t;
        } else {
            i = dybVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean a0(String str, boolean z) {
        apb apbVar = this.F;
        if (apbVar != null) {
            bm.r(apbVar);
            this.F = null;
            this.E = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        if (z) {
                            dk.r0(this, ii6.M0(2131743746, null), ii6.M0(2131745136, null), null);
                            return false;
                        }
                        g0(eyb.j7, ii6.M0(2131745136, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            dk.r0(this, ii6.M0(2131743746, null), ii6.M0(2131745139, null), null);
                            return false;
                        }
                        g0(eyb.j7, ii6.M0(2131745139, null));
                        return false;
                    }
                }
            } else {
                g0(eyb.j7, ii6.M0(2131745139, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    dk.r0(this, ii6.M0(2131743746, null), ii6.M0(2131745138, null), null);
                    return false;
                }
                g0(eyb.j7, ii6.M0(2131745138, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    g0(eyb.q6, ii6.a0("SetUrlAvailable", null, 2131745142, str));
                    return true;
                }
                g0(eyb.z6, ii6.M0(2131745141, null));
                this.E = str;
                apb apbVar2 = new apb(this, str, (byte) 7);
                this.F = apbVar2;
                bm.g3(apbVar2, 300L);
            }
            return true;
        } else if (z) {
            dk.r0(this, ii6.M0(2131743746, null), ii6.M0(2131745137, null), null);
            return false;
        } else {
            g0(eyb.j7, ii6.M0(2131745137, null));
            return false;
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.dd));
        hashSet.add(Integer.valueOf(eyb.xb));
        hashSet.add(Integer.valueOf(eyb.wb));
        hashSet.add(Integer.valueOf(eyb.vb));
        hashSet.add(Integer.valueOf(eyb.ub));
        hashSet.add(Integer.valueOf(eyb.nb));
        hashSet.add(Integer.valueOf(eyb.mb));
        hashSet.add(Integer.valueOf(eyb.qb));
        hashSet.add(Integer.valueOf(eyb.pb));
        hashSet.add(Integer.valueOf(eyb.ob));
        hashSet.add(Integer.valueOf(eyb.lb));
        hashSet.add(Integer.valueOf(eyb.na));
        hashSet.add(Integer.valueOf(eyb.Oc));
        hashSet.add(Integer.valueOf(eyb.la));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.q6));
        hashSet.add(Integer.valueOf(eyb.z6));
        hashSet.add(Integer.valueOf(eyb.j7));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    public final void b0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new u2b(this, str, (byte) 13), 2);
    }

    public final void c0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            cg4.g(e, true);
        }
        eyb.H1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(ii6.M0(2131747963, null));
        } else {
            aVar.setTitle(ii6.M0(2131751177, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 19));
        this.c = this.actionBar.x().d(1, ii6.M0(2131751313, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        gzb.h(eyb.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new y52((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = eyb.X5;
        gzb.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, j3f.o(-1, -2));
        wl5 wl5Var = new wl5(context, 23);
        this.s = wl5Var;
        wl5Var.setText(ii6.M0(2131748918, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = eyb.B6;
        gzb.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = eyb.A6;
        gzb.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor4.setGravity(i | 16);
        this.b.setBackgroundDrawable(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(ii6.M0(2131743732, null));
        gzb.v(this.b, i4, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, j3f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final h1c b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                h1c h1cVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        bm.w1(h1cVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = h1cVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new xdc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, j3f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        gzb.D(this.w, i3, null);
        gzb.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, j3f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        gzb.D(this.a, i3, null);
        gzb.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(ii6.M0(2131745135, null));
        gzb.v(this.a, i4, null);
        this.a.setCursorSize(bm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, j3f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final h1c b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                h1c h1cVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        bm.w1(h1cVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = h1cVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new qm6(this, (byte) 20));
        if (z) {
            this.a.setOnFocusChangeListener(new cu0(this, (byte) 19));
        }
        ovb ovbVar = new ovb(context);
        this.e = ovbVar;
        int i5 = eyb.V6;
        gzb.Z(ovbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, j3f.o(-1, -2));
        ovb ovbVar2 = new ovb(context);
        this.d = ovbVar2;
        ovbVar2.getTextView().setMovementMethod(new xl((byte) 3));
        gzb.C(this.d.getTextView(), eyb.E6, null);
        ovb ovbVar3 = this.d;
        if (z) {
            ovbVar3.setText(bm.V2(ii6.M0(2131743741, null)));
        } else {
            SpannableStringBuilder V2 = bm.V2(ii6.M0(2131743700, null));
            this.H = V2;
            ovbVar3.setText(V2);
        }
        linearLayout2.addView(this.d, j3f.o(-1, -2));
        ovb ovbVar4 = this.d;
        if (z) {
            gzb.Z(ovbVar4, context, 2131231235, i5);
            d1c d1cVar = new d1c(context, this.parentLayout, 1);
            this.f = d1cVar;
            linearLayout2.addView(d1cVar, j3f.o(-1, -2));
            wwb wwbVar = new wwb(context);
            this.h = wwbVar;
            xv9 K0 = eyb.K0(true);
            czb M = gzb.M(i2);
            czb M2 = gzb.M(eyb.c6);
            wwbVar.setBackground(K0);
            gzb.j(wwbVar, K0, M, M2, null);
            this.h.b(ii6.M0(2131743357, null), false);
            linearLayout2.addView(this.h, j3f.o(-1, -2));
            this.h.setOnClickListener(new jsb(this, context, (byte) 4));
            ovb ovbVar5 = new ovb(context);
            this.n = ovbVar5;
            ovbVar5.setText(bm.V2(ii6.M0(2131743356, null)));
            gzb.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, j3f.o(-1, -2));
        } else {
            gzb.Z(ovbVar4, context, 2131231236, i5);
        }
        TLRPC.TL_theme tL_theme = this.L;
        if (tL_theme != null) {
            this.G = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor7 = this.b;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor8 = this.a;
            editTextBoldCursor8.setSelection(editTextBoldCursor8.length());
            this.G = false;
        }
        return this.fragmentView;
    }

    public final void d0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            cg4.g(e, true);
        }
        dk.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        de deVar;
        de deVar2;
        int i3 = sv7.N2;
        cyb cybVar = this.K;
        dyb dybVar = this.J;
        if (i == i3) {
            dyb dybVar2 = (dyb) objArr[0];
            cyb cybVar2 = (cyb) objArr[1];
            if (dybVar2 == dybVar && cybVar2 == cybVar && (deVar2 = this.r) != null) {
                try {
                    deVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                eyb.q(dybVar, true, false);
                finishFragment();
            }
        } else if (i == sv7.O2) {
            dyb dybVar3 = (dyb) objArr[0];
            cyb cybVar3 = (cyb) objArr[1];
            if (dybVar3 == dybVar && cybVar3 == cybVar && (deVar = this.r) != null) {
                try {
                    deVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            }
        }
    }

    public final void e0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void f0() {
        if (!a0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            dk.r0(this, ii6.M0(2131743746, null), ii6.M0(2131743733, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            de deVar = new de(3, null, getParentActivity());
            this.r = deVar;
            deVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            dyb dybVar = this.J;
            dybVar.a = obj;
            dybVar.G.slug = this.a.getText().toString();
            eyb.v1(dybVar, true, true, true);
            return;
        }
        String str2 = tL_theme.slug;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = tL_theme.title;
        if (str4 != null) {
            str3 = str4;
        }
        String obj2 = this.a.getText().toString();
        String obj3 = this.b.getText().toString();
        if (str2.equals(obj2) && str3.equals(obj3)) {
            finishFragment();
            return;
        }
        this.r = new de(3, null, getParentActivity());
        TL_account.updateTheme updatetheme = new TL_account.updateTheme();
        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
        tL_inputTheme.id = tL_theme.id;
        tL_inputTheme.access_hash = tL_theme.access_hash;
        updatetheme.theme = tL_inputTheme;
        updatetheme.format = "android";
        updatetheme.slug = obj2;
        int i = updatetheme.flags;
        updatetheme.title = obj3;
        updatetheme.flags = i | 3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new u2b(this, updatetheme, (byte) 14), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new pu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void g0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        ovb ovbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            ovbVar.setVisibility(8);
            ovb ovbVar2 = this.d;
            if (z) {
                gzb.Z(ovbVar2, getParentActivity(), 2131231235, eyb.V6);
                return;
            } else {
                gzb.Z(ovbVar2, getParentActivity(), 2131231236, eyb.V6);
                return;
            }
        }
        ovbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        ovb ovbVar3 = this.d;
        if (z) {
            gzb.Z(ovbVar3, getParentActivity(), 2131231237, eyb.V6);
        } else {
            ovbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.e6));
        arrayList.add(new izb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.f6));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Pc));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Qc));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Fd));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Lb));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Hd));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Nb));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Jd));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Ob));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Ld));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Qb));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Yd));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.dc));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Zd));
        arrayList.add(new izb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Yb));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, sv7.N2);
        getNotificationCenter().b(this, sv7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, sv7.N2);
        getNotificationCenter().n(this, sv7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!mj7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            bm.H3(this.a);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                gzb.l(editTextBoldCursor, 30, eyb.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                gzb.l(editTextBoldCursor2, 30, eyb.A6, null);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            bm.H3(this.a);
        }
    }
}
