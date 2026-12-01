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
public final class awb extends e implements jr7 {
    public String E;
    public sdb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final btb J;
    public final atb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public lqb d;
    public lqb e;
    public vvb f;
    public trb h;
    public lqb n;
    public hd r;
    public mi5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public awb(btb btbVar, atb atbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = btbVar;
        this.K = atbVar;
        if (atbVar != null) {
            tL_theme = atbVar.r;
        } else {
            tL_theme = btbVar.G;
        }
        this.L = tL_theme;
        if (atbVar != null) {
            i = atbVar.t;
        } else {
            i = btbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean Y(String str, boolean z) {
        sdb sdbVar = this.F;
        if (sdbVar != null) {
            gl.r(sdbVar);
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
                            ij.r0(this, ve6.M0(2131743835, null), ve6.M0(2131745222, null), null);
                            return false;
                        }
                        e0(ctb.p7, ve6.M0(2131745222, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            ij.r0(this, ve6.M0(2131743835, null), ve6.M0(2131745225, null), null);
                            return false;
                        }
                        e0(ctb.p7, ve6.M0(2131745225, null));
                        return false;
                    }
                }
            } else {
                e0(ctb.p7, ve6.M0(2131745225, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    ij.r0(this, ve6.M0(2131743835, null), ve6.M0(2131745224, null), null);
                    return false;
                }
                e0(ctb.p7, ve6.M0(2131745224, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    e0(ctb.w6, ve6.a0("SetUrlAvailable", null, 2131745228, str));
                    return true;
                }
                e0(ctb.F6, ve6.M0(2131745227, null));
                this.E = str;
                sdb sdbVar2 = new sdb(this, str, (byte) 14);
                this.F = sdbVar2;
                gl.e3(sdbVar2, 300L);
            }
            return true;
        } else if (z) {
            ij.r0(this, ve6.M0(2131743835, null), ve6.M0(2131745223, null), null);
            return false;
        } else {
            e0(ctb.p7, ve6.M0(2131745223, null));
            return false;
        }
    }

    public final void Z(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new fxa(this, str, (byte) 14), 2);
    }

    public final void a0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ae4.g(e, true);
        }
        ctb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.jd));
        hashSet.add(Integer.valueOf(ctb.Db));
        hashSet.add(Integer.valueOf(ctb.Cb));
        hashSet.add(Integer.valueOf(ctb.Bb));
        hashSet.add(Integer.valueOf(ctb.Ab));
        hashSet.add(Integer.valueOf(ctb.tb));
        hashSet.add(Integer.valueOf(ctb.sb));
        hashSet.add(Integer.valueOf(ctb.wb));
        hashSet.add(Integer.valueOf(ctb.vb));
        hashSet.add(Integer.valueOf(ctb.ub));
        hashSet.add(Integer.valueOf(ctb.rb));
        hashSet.add(Integer.valueOf(ctb.ta));
        hashSet.add(Integer.valueOf(ctb.Uc));
        hashSet.add(Integer.valueOf(ctb.ra));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.w6));
        hashSet.add(Integer.valueOf(ctb.F6));
        hashSet.add(Integer.valueOf(ctb.p7));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    public final void b0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ae4.g(e, true);
        }
        ij.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    public final void c0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(ve6.M0(2131747998, null));
        } else {
            aVar.setTitle(ve6.M0(2131751175, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 19));
        this.c = this.actionBar.x().e(1, ve6.M0(2131751311, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        aub.h(ctb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new q02((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = ctb.d6;
        aub.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, uxe.o(-1, -2));
        mi5 mi5Var = new mi5(context, 23);
        this.s = mi5Var;
        mi5Var.setText(ve6.M0(2131748943, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = ctb.H6;
        aub.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = ctb.G6;
        aub.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (ve6.a0) {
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
        this.b.setHint(ve6.M0(2131743821, null));
        aub.v(this.b, i4, null);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, uxe.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final awb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                awb awbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        gl.u1(awbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = awbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new s8c(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, uxe.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().N2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        aub.D(this.w, i3, null);
        aub.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, uxe.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        aub.D(this.a, i3, null);
        aub.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(ve6.M0(2131745221, null));
        aub.v(this.a, i4, null);
        this.a.setCursorSize(gl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, uxe.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final awb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                awb awbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        gl.u1(awbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = awbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new vk6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new ft0(this, (byte) 19));
        }
        lqb lqbVar = new lqb(context);
        this.e = lqbVar;
        int i5 = ctb.b7;
        aub.Z(lqbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, uxe.o(-1, -2));
        lqb lqbVar2 = new lqb(context);
        this.d = lqbVar2;
        lqbVar2.getTextView().setMovementMethod(new cl((byte) 3));
        aub.C(this.d.getTextView(), ctb.K6, null);
        lqb lqbVar3 = this.d;
        if (z) {
            lqbVar3.setText(gl.T2(ve6.M0(2131743830, null)));
        } else {
            SpannableStringBuilder T2 = gl.T2(ve6.M0(2131743789, null));
            this.H = T2;
            lqbVar3.setText(T2);
        }
        linearLayout2.addView(this.d, uxe.o(-1, -2));
        lqb lqbVar4 = this.d;
        if (z) {
            aub.Z(lqbVar4, context, 2131231235, i5);
            vvb vvbVar = new vvb(context, this.parentLayout, 1);
            this.f = vvbVar;
            linearLayout2.addView(vvbVar, uxe.o(-1, -2));
            trb trbVar = new trb(context);
            this.h = trbVar;
            rf0 L0 = ctb.L0(true);
            wtb M = aub.M(i2);
            wtb M2 = aub.M(ctb.i6);
            trbVar.setBackground(L0);
            aub.j(trbVar, L0, M, M2, null);
            this.h.b(ve6.M0(2131743446, null), false);
            linearLayout2.addView(this.h, uxe.o(-1, -2));
            this.h.setOnClickListener(new gnb(this, context, (byte) 3));
            lqb lqbVar5 = new lqb(context);
            this.n = lqbVar5;
            lqbVar5.setText(gl.T2(ve6.M0(2131743445, null)));
            aub.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, uxe.o(-1, -2));
        } else {
            aub.Z(lqbVar4, context, 2131231236, i5);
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

    public final void d0() {
        if (!Y(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            ij.r0(this, ve6.M0(2131743835, null), ve6.M0(2131743822, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            hd hdVar = new hd(3, null, getParentActivity());
            this.r = hdVar;
            hdVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            btb btbVar = this.J;
            btbVar.a = obj;
            btbVar.G.slug = this.a.getText().toString();
            ctb.v1(btbVar, true, true, true);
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
        this.r = new hd(3, null, getParentActivity());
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new fxa(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new st0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hd hdVar;
        hd hdVar2;
        int i3 = nr7.L2;
        atb atbVar = this.K;
        btb btbVar = this.J;
        if (i == i3) {
            btb btbVar2 = (btb) objArr[0];
            atb atbVar2 = (atb) objArr[1];
            if (btbVar2 == btbVar && atbVar2 == atbVar && (hdVar2 = this.r) != null) {
                try {
                    hdVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                ctb.t(btbVar, true, false);
                finishFragment();
            }
        } else if (i == nr7.M2) {
            btb btbVar3 = (btb) objArr[0];
            atb atbVar3 = (atb) objArr[1];
            if (btbVar3 == btbVar && atbVar3 == atbVar && (hdVar = this.r) != null) {
                try {
                    hdVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
            }
        }
    }

    public final void e0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        lqb lqbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            lqbVar.setVisibility(8);
            lqb lqbVar2 = this.d;
            if (z) {
                aub.Z(lqbVar2, getParentActivity(), 2131231235, ctb.b7);
                return;
            } else {
                aub.Z(lqbVar2, getParentActivity(), 2131231236, ctb.b7);
                return;
            }
        }
        lqbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        lqb lqbVar3 = this.d;
        if (z) {
            aub.Z(lqbVar3, getParentActivity(), 2131231237, ctb.b7);
        } else {
            lqbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.k6));
        arrayList.add(new cub(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l6));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Vc));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Wc));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ld));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Rb));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Nd));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Tb));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Pd));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ub));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Rd));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Wb));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.ee));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.jc));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.fe));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, nr7.L2);
        getNotificationCenter().b(this, nr7.M2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, nr7.L2);
        getNotificationCenter().n(this, nr7.M2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!fg7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            gl.F3(this.a);
        }
        gl.W2(getParentActivity(), this.classGuid);
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                aub.l(editTextBoldCursor, 30, ctb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                aub.l(editTextBoldCursor2, 30, ctb.G6, null);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            gl.F3(this.a);
        }
    }
}
