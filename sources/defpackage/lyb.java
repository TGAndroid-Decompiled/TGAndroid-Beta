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
public final class lyb extends e implements nt7 {
    public String E;
    public xdb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final kvb J;
    public final jvb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public s7 c;
    public tsb d;
    public tsb e;
    public fyb f;
    public bub h;
    public tsb n;
    public qd r;
    public pj5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public lyb(kvb kvbVar, jvb jvbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = kvbVar;
        this.K = jvbVar;
        if (jvbVar != null) {
            tL_theme = jvbVar.r;
        } else {
            tL_theme = kvbVar.G;
        }
        this.L = tL_theme;
        if (jvbVar != null) {
            i = jvbVar.t;
        } else {
            i = kvbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        xdb xdbVar = this.F;
        if (xdbVar != null) {
            pl.r(xdbVar);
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
                            rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131745174, null), null);
                            return false;
                        }
                        f0(lvb.p7, ag6.M0(2131745174, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131745177, null), null);
                            return false;
                        }
                        f0(lvb.p7, ag6.M0(2131745177, null));
                        return false;
                    }
                }
            } else {
                f0(lvb.p7, ag6.M0(2131745177, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131745176, null), null);
                    return false;
                }
                f0(lvb.p7, ag6.M0(2131745176, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    f0(lvb.w6, ag6.a0("SetUrlAvailable", null, 2131745180, str));
                    return true;
                }
                f0(lvb.F6, ag6.M0(2131745179, null));
                this.E = str;
                xdb xdbVar2 = new xdb(this, str, (byte) 26);
                this.F = xdbVar2;
                pl.f3(xdbVar2, 300L);
            }
            return true;
        } else if (z) {
            rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131745175, null), null);
            return false;
        } else {
            f0(lvb.p7, ag6.M0(2131745175, null));
            return false;
        }
    }

    public final void a0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new oza(this, str, (byte) 14), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.jd));
        hashSet.add(Integer.valueOf(lvb.Db));
        hashSet.add(Integer.valueOf(lvb.Cb));
        hashSet.add(Integer.valueOf(lvb.Bb));
        hashSet.add(Integer.valueOf(lvb.Ab));
        hashSet.add(Integer.valueOf(lvb.tb));
        hashSet.add(Integer.valueOf(lvb.sb));
        hashSet.add(Integer.valueOf(lvb.wb));
        hashSet.add(Integer.valueOf(lvb.vb));
        hashSet.add(Integer.valueOf(lvb.ub));
        hashSet.add(Integer.valueOf(lvb.rb));
        hashSet.add(Integer.valueOf(lvb.ta));
        hashSet.add(Integer.valueOf(lvb.Uc));
        hashSet.add(Integer.valueOf(lvb.ra));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.w6));
        hashSet.add(Integer.valueOf(lvb.F6));
        hashSet.add(Integer.valueOf(lvb.p7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ef4.g(e, true);
        }
        lvb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ef4.g(e, true);
        }
        rj.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(ag6.M0(2131747995, null));
        } else {
            aVar.setTitle(ag6.M0(2131751175, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 19));
        this.c = this.actionBar.w().e(1, ag6.M0(2131751311, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        jwb.h(lvb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new d12((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = lvb.d6;
        jwb.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, j0f.o(-1, -2));
        pj5 pj5Var = new pj5(context, 23);
        this.s = pj5Var;
        pj5Var.setText(ag6.M0(2131748943, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = lvb.H6;
        jwb.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = lvb.G6;
        jwb.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (ag6.a0) {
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
        this.b.setHint(ag6.M0(2131743770, null));
        jwb.v(this.b, i4, null);
        this.b.setCursorSize(pl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, j0f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final lyb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                s7 s7Var;
                byte b = r2;
                lyb lybVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        pl.v1(lybVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (s7Var = lybVar.c) == null) {
                            return false;
                        }
                        s7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new bbc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, j0f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        jwb.D(this.w, i3, null);
        jwb.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, j0f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        jwb.D(this.a, i3, null);
        jwb.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(ag6.M0(2131745173, null));
        jwb.v(this.a, i4, null);
        this.a.setCursorSize(pl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, j0f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final lyb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                s7 s7Var;
                byte b = r2;
                lyb lybVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        pl.v1(lybVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (s7Var = lybVar.c) == null) {
                            return false;
                        }
                        s7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new am6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new st0(this, (byte) 19));
        }
        tsb tsbVar = new tsb(context);
        this.e = tsbVar;
        int i5 = lvb.b7;
        jwb.Z(tsbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, j0f.o(-1, -2));
        tsb tsbVar2 = new tsb(context);
        this.d = tsbVar2;
        tsbVar2.getTextView().setMovementMethod(new ll((byte) 3));
        jwb.C(this.d.getTextView(), lvb.K6, null);
        tsb tsbVar3 = this.d;
        if (z) {
            tsbVar3.setText(pl.U2(ag6.M0(2131743779, null)));
        } else {
            SpannableStringBuilder U2 = pl.U2(ag6.M0(2131743738, null));
            this.H = U2;
            tsbVar3.setText(U2);
        }
        linearLayout2.addView(this.d, j0f.o(-1, -2));
        tsb tsbVar4 = this.d;
        if (z) {
            jwb.Z(tsbVar4, context, 2131231235, i5);
            fyb fybVar = new fyb(context, this.parentLayout, 1);
            this.f = fybVar;
            linearLayout2.addView(fybVar, j0f.o(-1, -2));
            bub bubVar = new bub(context);
            this.h = bubVar;
            fg0 L0 = lvb.L0(true);
            fwb M = jwb.M(i2);
            fwb M2 = jwb.M(lvb.i6);
            bubVar.setBackground(L0);
            jwb.j(bubVar, L0, M, M2, null);
            this.h.b(ag6.M0(2131743395, null), false);
            linearLayout2.addView(this.h, j0f.o(-1, -2));
            this.h.setOnClickListener(new npb(this, context, (byte) 4));
            tsb tsbVar5 = new tsb(context);
            this.n = tsbVar5;
            tsbVar5.setText(pl.U2(ag6.M0(2131743394, null)));
            jwb.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, j0f.o(-1, -2));
        } else {
            jwb.Z(tsbVar4, context, 2131231236, i5);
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

    public final void d0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qd qdVar;
        qd qdVar2;
        int i3 = rt7.N2;
        jvb jvbVar = this.K;
        kvb kvbVar = this.J;
        if (i == i3) {
            kvb kvbVar2 = (kvb) objArr[0];
            jvb jvbVar2 = (jvb) objArr[1];
            if (kvbVar2 == kvbVar && jvbVar2 == jvbVar && (qdVar2 = this.r) != null) {
                try {
                    qdVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                lvb.t(kvbVar, true, false);
                finishFragment();
            }
        } else if (i == rt7.O2) {
            kvb kvbVar3 = (kvb) objArr[0];
            jvb jvbVar3 = (jvb) objArr[1];
            if (kvbVar3 == kvbVar && jvbVar3 == jvbVar && (qdVar = this.r) != null) {
                try {
                    qdVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131743771, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            qd qdVar = new qd(3, null, getParentActivity());
            this.r = qdVar;
            qdVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            kvb kvbVar = this.J;
            kvbVar.a = obj;
            kvbVar.G.slug = this.a.getText().toString();
            lvb.v1(kvbVar, true, true, true);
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
        this.r = new qd(3, null, getParentActivity());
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new oza(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new fu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        tsb tsbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            tsbVar.setVisibility(8);
            tsb tsbVar2 = this.d;
            if (z) {
                jwb.Z(tsbVar2, getParentActivity(), 2131231235, lvb.b7);
                return;
            } else {
                jwb.Z(tsbVar2, getParentActivity(), 2131231236, lvb.b7);
                return;
            }
        }
        tsbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        tsb tsbVar3 = this.d;
        if (z) {
            jwb.Z(tsbVar3, getParentActivity(), 2131231237, lvb.b7);
        } else {
            tsbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.k6));
        arrayList.add(new lwb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l6));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Vc));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Wc));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ld));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Rb));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Nd));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Tb));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Pd));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ub));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Rd));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Wb));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ee));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.jc));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.fe));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rt7.N2);
        getNotificationCenter().b(this, rt7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rt7.N2);
        getNotificationCenter().n(this, rt7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!kh7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            pl.G3(this.a);
        }
        pl.X2(getParentActivity(), this.classGuid);
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                jwb.l(editTextBoldCursor, 30, lvb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                jwb.l(editTextBoldCursor2, 30, lvb.G6, null);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            pl.G3(this.a);
        }
    }
}
