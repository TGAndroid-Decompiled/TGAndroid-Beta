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
public final class j1c extends e implements qv7 {
    public String E;
    public cpb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final fyb J;
    public final eyb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public qvb d;
    public qvb e;
    public f1c f;
    public ywb h;
    public qvb n;
    public de r;
    public yl5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public j1c(fyb fybVar, eyb eybVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = fybVar;
        this.K = eybVar;
        if (eybVar != null) {
            tL_theme = eybVar.r;
        } else {
            tL_theme = fybVar.G;
        }
        this.L = tL_theme;
        if (eybVar != null) {
            i = eybVar.t;
        } else {
            i = fybVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean a0(String str, boolean z) {
        cpb cpbVar = this.F;
        if (cpbVar != null) {
            bm.r(cpbVar);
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
                            dk.r0(this, ki6.M0(2131743746, null), ki6.M0(2131745136, null), null);
                            return false;
                        }
                        g0(gyb.j7, ki6.M0(2131745136, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            dk.r0(this, ki6.M0(2131743746, null), ki6.M0(2131745139, null), null);
                            return false;
                        }
                        g0(gyb.j7, ki6.M0(2131745139, null));
                        return false;
                    }
                }
            } else {
                g0(gyb.j7, ki6.M0(2131745139, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    dk.r0(this, ki6.M0(2131743746, null), ki6.M0(2131745138, null), null);
                    return false;
                }
                g0(gyb.j7, ki6.M0(2131745138, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    g0(gyb.q6, ki6.a0("SetUrlAvailable", null, 2131745142, str));
                    return true;
                }
                g0(gyb.z6, ki6.M0(2131745141, null));
                this.E = str;
                cpb cpbVar2 = new cpb(this, str, (byte) 7);
                this.F = cpbVar2;
                bm.g3(cpbVar2, 300L);
            }
            return true;
        } else if (z) {
            dk.r0(this, ki6.M0(2131743746, null), ki6.M0(2131745137, null), null);
            return false;
        } else {
            g0(gyb.j7, ki6.M0(2131745137, null));
            return false;
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.dd));
        hashSet.add(Integer.valueOf(gyb.xb));
        hashSet.add(Integer.valueOf(gyb.wb));
        hashSet.add(Integer.valueOf(gyb.vb));
        hashSet.add(Integer.valueOf(gyb.ub));
        hashSet.add(Integer.valueOf(gyb.nb));
        hashSet.add(Integer.valueOf(gyb.mb));
        hashSet.add(Integer.valueOf(gyb.qb));
        hashSet.add(Integer.valueOf(gyb.pb));
        hashSet.add(Integer.valueOf(gyb.ob));
        hashSet.add(Integer.valueOf(gyb.lb));
        hashSet.add(Integer.valueOf(gyb.na));
        hashSet.add(Integer.valueOf(gyb.Oc));
        hashSet.add(Integer.valueOf(gyb.la));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.q6));
        hashSet.add(Integer.valueOf(gyb.z6));
        hashSet.add(Integer.valueOf(gyb.j7));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    public final void b0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new w2b(this, str, (byte) 13), 2);
    }

    public final void c0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            cg4.g(e, true);
        }
        gyb.H1(this.J, this.K, tL_theme, this.currentAccount, false);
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
            aVar.setTitle(ki6.M0(2131747963, null));
        } else {
            aVar.setTitle(ki6.M0(2131751177, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 19));
        this.c = this.actionBar.x().d(1, ki6.M0(2131751313, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        izb.h(gyb.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new y52((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = gyb.X5;
        izb.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, l3f.o(-1, -2));
        yl5 yl5Var = new yl5(context, 23);
        this.s = yl5Var;
        yl5Var.setText(ki6.M0(2131748918, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = gyb.B6;
        izb.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = gyb.A6;
        izb.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (ki6.a0) {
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
        this.b.setHint(ki6.M0(2131743732, null));
        izb.v(this.b, i4, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, l3f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final j1c b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                j1c j1cVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        bm.w1(j1cVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = j1cVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new zdc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, l3f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        izb.D(this.w, i3, null);
        izb.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, l3f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        izb.D(this.a, i3, null);
        izb.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(ki6.M0(2131745135, null));
        izb.v(this.a, i4, null);
        this.a.setCursorSize(bm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, l3f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final j1c b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                j1c j1cVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        bm.w1(j1cVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = j1cVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new sm6(this, (byte) 20));
        if (z) {
            this.a.setOnFocusChangeListener(new cu0(this, (byte) 19));
        }
        qvb qvbVar = new qvb(context);
        this.e = qvbVar;
        int i5 = gyb.V6;
        izb.Z(qvbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, l3f.o(-1, -2));
        qvb qvbVar2 = new qvb(context);
        this.d = qvbVar2;
        qvbVar2.getTextView().setMovementMethod(new xl((byte) 3));
        izb.C(this.d.getTextView(), gyb.E6, null);
        qvb qvbVar3 = this.d;
        if (z) {
            qvbVar3.setText(bm.V2(ki6.M0(2131743741, null)));
        } else {
            SpannableStringBuilder V2 = bm.V2(ki6.M0(2131743700, null));
            this.H = V2;
            qvbVar3.setText(V2);
        }
        linearLayout2.addView(this.d, l3f.o(-1, -2));
        qvb qvbVar4 = this.d;
        if (z) {
            izb.Z(qvbVar4, context, 2131231235, i5);
            f1c f1cVar = new f1c(context, this.parentLayout, 1);
            this.f = f1cVar;
            linearLayout2.addView(f1cVar, l3f.o(-1, -2));
            ywb ywbVar = new ywb(context);
            this.h = ywbVar;
            zv9 K0 = gyb.K0(true);
            ezb M = izb.M(i2);
            ezb M2 = izb.M(gyb.c6);
            ywbVar.setBackground(K0);
            izb.j(ywbVar, K0, M, M2, null);
            this.h.b(ki6.M0(2131743357, null), false);
            linearLayout2.addView(this.h, l3f.o(-1, -2));
            this.h.setOnClickListener(new msb(this, context, (byte) 4));
            qvb qvbVar5 = new qvb(context);
            this.n = qvbVar5;
            qvbVar5.setText(bm.V2(ki6.M0(2131743356, null)));
            izb.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, l3f.o(-1, -2));
        } else {
            izb.Z(qvbVar4, context, 2131231236, i5);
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
        int i3 = uv7.N2;
        eyb eybVar = this.K;
        fyb fybVar = this.J;
        if (i == i3) {
            fyb fybVar2 = (fyb) objArr[0];
            eyb eybVar2 = (eyb) objArr[1];
            if (fybVar2 == fybVar && eybVar2 == eybVar && (deVar2 = this.r) != null) {
                try {
                    deVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                gyb.q(fybVar, true, false);
                finishFragment();
            }
        } else if (i == uv7.O2) {
            fyb fybVar3 = (fyb) objArr[0];
            eyb eybVar3 = (eyb) objArr[1];
            if (fybVar3 == fybVar && eybVar3 == eybVar && (deVar = this.r) != null) {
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
            dk.r0(this, ki6.M0(2131743746, null), ki6.M0(2131743733, null), null);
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
            fyb fybVar = this.J;
            fybVar.a = obj;
            fybVar.G.slug = this.a.getText().toString();
            gyb.v1(fybVar, true, true, true);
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new w2b(this, updatetheme, (byte) 14), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new pu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void g0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        qvb qvbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            qvbVar.setVisibility(8);
            qvb qvbVar2 = this.d;
            if (z) {
                izb.Z(qvbVar2, getParentActivity(), 2131231235, gyb.V6);
                return;
            } else {
                izb.Z(qvbVar2, getParentActivity(), 2131231236, gyb.V6);
                return;
            }
        }
        qvbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        qvb qvbVar3 = this.d;
        if (z) {
            izb.Z(qvbVar3, getParentActivity(), 2131231237, gyb.V6);
        } else {
            qvbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.e6));
        arrayList.add(new kzb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.f6));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Pc));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Qc));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Fd));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Lb));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Hd));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Nb));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Jd));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Ob));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Ld));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Qb));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Yd));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.dc));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Zd));
        arrayList.add(new kzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Yb));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, uv7.N2);
        getNotificationCenter().b(this, uv7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, uv7.N2);
        getNotificationCenter().n(this, uv7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!oj7.e1().getBoolean("view_animations", true) && this.I) {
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
                izb.l(editTextBoldCursor, 30, gyb.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                izb.l(editTextBoldCursor2, 30, gyb.A6, null);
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
