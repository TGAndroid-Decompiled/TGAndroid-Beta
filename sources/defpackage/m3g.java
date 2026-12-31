package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class m3g extends mgf {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public kna Q;
    public n7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public k61 d0;
    public wud e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public l49 h0;
    public u65 n;
    public boolean r;
    public sz9 x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final wv2 M = new wv2(this, (byte) 7);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final j29 Y = new j29(this, (byte) 1);

    public static void k0(View view, boolean z, boolean z2) {
        float f;
        float f2;
        view.animate().cancel();
        view.setEnabled(z);
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 0.5f;
        }
        int i = 0;
        if (!z2) {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
            return;
        }
        view.setVisibility(0);
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(t43.h).withEndAction(new xw7(view, z, (byte) 27)).start();
    }

    public static boolean l0(s8d s8dVar) {
        if (s8dVar != null && !s8dVar.bot && !s8dVar.self && !iif.z(s8dVar) && !iif.C(s8dVar.id)) {
            return true;
        }
        return false;
    }

    public static String s0(String str) {
        Uri y1 = wzf.y1(str);
        if ("ton".equalsIgnoreCase(y1.getScheme())) {
            if ("transfer".equalsIgnoreCase(y1.getAuthority()) && y1.getPathSegments().size() == 1) {
                String str2 = y1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!wzf.E0(y1)) {
            return null;
        } else {
            String z1 = wzf.z1(y1);
            if (z1 != null) {
                return "@".concat(z1);
            }
            String queryParameter = y1.getQueryParameter("to");
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            if (!queryParameter.startsWith("@") && !queryParameter.matches("[a-zA-Z0-9_]{1,32}")) {
                if (!WalletEngine2.isValidRecipientAddress(queryParameter)) {
                    return null;
                }
                return queryParameter;
            }
            if (queryParameter.startsWith("@")) {
                queryParameter = queryParameter.substring(1);
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            return "@".concat(queryParameter);
        }
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.a.z1();
        boolean z = true;
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        zaVar.j3.r = false;
        zaVar.l(new pma(this, (byte) 25));
        kna knaVar = new kna((byte) 15, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.R = n7Var;
        bwe.X(n7Var, ave.A6, getResourceProvider());
        n7 n7Var2 = this.R;
        xve K = bwe.K(0.72f, ave.B6);
        bwe.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(rf6.M0(2131742604, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        knaVar.addView(this.R, g2i.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(rf6.M0(2131742441, null));
        TextView textView2 = this.S;
        int i = ave.h6;
        bwe.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(pm.o());
        this.S.setGravity(17);
        this.S.setSingleLine(true);
        this.S.setMinWidth(pm.M(58.0f));
        this.S.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        int q1 = ave.q1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = pm.M(16.0f);
        int q12 = ave.q1(0.18f, getThemedColor(i));
        bwe.R(textView3, ave.h0(M, M, M, M, q1, q12, q12), bwe.K(0.1f, i), bwe.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new i3g(this, (byte) 2));
        u8i.b(this.S, 0.04f, 1.2f);
        knaVar.addView(this.S, g2i.d(-2, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new yhb(this, (byte) 11));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(2131232709);
        bwe.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        bwe.R(this.T, ave.d0(ave.q1(0.12f, getThemedColor(i)), 1, -1), null, bwe.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(rf6.M0(2131742412, null));
        this.T.setOnClickListener(new i3g(this, (byte) 3));
        knaVar.addView(this.T, g2i.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        r0(false);
        this.Q = knaVar;
        sz9 sz9Var = new sz9(true);
        this.x = sz9Var;
        sz9Var.a = new w6b(this, (byte) 8);
        getNotificationCenter().b(this.M, ws7.U0);
        cw6.e0(this.currentAccount).Q0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        wi7.c0(i2).a.b(new nu(i2, 0, new h3g(this), (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(pm.M(14.0f), pm.M(10.0f), pm.M(14.0f), pm.M(10.0f));
        int themedColor = getThemedColor(ave.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, themedColor), themedColor, themedColor}));
        k61 k61Var = new k61(getResourceProvider(), context, true);
        k61Var.setRoundRadius(24);
        this.d0 = k61Var;
        k61Var.setText(rf6.M0(2131742560, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new i3g(this, (byte) 1));
        k61 k61Var2 = this.d0;
        if (k61Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            k61Var2.setEnabled(z);
        }
        this.Z.addView(this.d0, g2i.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.Z, g2i.e(-1, 68, 87));
        this.a.j3.O(false);
        return this.fragmentView;
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        float f;
        ArrayList arrayList2;
        int i;
        int i2;
        int i3;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (this.Q != null) {
            arrayList.add(aff.F(pm.M(4.0f)));
            kgfVar.V();
            arrayList.add(aff.v(rf6.M0(2131742425, null)));
            kna knaVar = this.Q;
            aff affVar = new aff(-1);
            affVar.c = knaVar;
            affVar.A = 50;
            arrayList.add(affVar);
            kgfVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            int i4 = 0;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(ave.d0(getThemedColor(ave.c6), 2, -1));
                    boolean z = rf6.a0;
                    if (z) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable I = ave.I(pm.M(46.0f), getThemedColor(ave.xi));
                    this.b0 = I;
                    imageView.setImageDrawable(new in2(I, getParentActivity().getResources().getDrawable(2131231842).mutate()));
                    int i5 = i3 | 16;
                    if (z) {
                        f2 = 0.0f;
                    } else {
                        f2 = 11.0f;
                    }
                    if (z) {
                        f3 = 11.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    frameLayout.addView(imageView, g2i.d(46, 46.0f, i5, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    of4.v(16.0f, 2131742504, 1, textView, null);
                    bwe.X(textView, ave.A6, getResourceProvider());
                    textView.setTypeface(pm.o());
                    textView.setSingleLine();
                    textView.setGravity(i3);
                    if (z) {
                        f4 = 16.0f;
                    } else {
                        f4 = 72.0f;
                    }
                    if (z) {
                        f5 = 72.0f;
                    } else {
                        f5 = 16.0f;
                    }
                    frameLayout.addView(textView, g2i.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    bwe.X(this.L, ave.s6, getResourceProvider());
                    this.L.setSingleLine();
                    this.L.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.L.setGravity(i3);
                    TextView textView3 = this.L;
                    if (z) {
                        f6 = 16.0f;
                    } else {
                        f6 = 72.0f;
                    }
                    if (z) {
                        f7 = 72.0f;
                    } else {
                        f7 = 16.0f;
                    }
                    frameLayout.addView(textView3, g2i.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new i3g(this, (byte) 0));
                    this.K = frameLayout;
                }
                TextView textView4 = this.J;
                String str = this.H;
                if (str == null) {
                    str = rf6.M0(2131742504, null);
                }
                textView4.setText(str);
                this.L.setText(this.y);
                arrayList.add(aff.F(pm.M(12.0f)));
                kgfVar.V();
                FrameLayout frameLayout2 = this.K;
                aff affVar2 = new aff(-1);
                affVar2.c = frameLayout2;
                affVar2.A = 60;
                arrayList.add(affVar2);
                kgfVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = cw6.e0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList3.get(i6);
                    i6++;
                    float f9 = f8;
                    s8d b2 = getMessagesController().b2(Long.valueOf(((v1d) obj).peer.user_id));
                    if (l0(b2) && hashSet.add(Long.valueOf(b2.id))) {
                        arrayList2.add(b2);
                    }
                    f8 = f9;
                }
                f = f8;
                ArrayList arrayList4 = this.s;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    s8d s8dVar = (s8d) obj2;
                    if (hashSet.add(Long.valueOf(s8dVar.id))) {
                        arrayList2.add(s8dVar);
                    }
                }
            } else {
                f = 12.0f;
                arrayList2 = this.w;
            }
            int size3 = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                s8d s8dVar2 = (s8d) obj3;
                if (i8 == 0) {
                    arrayList.add(aff.F(pm.M(f)));
                    kgfVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(aff.v(rf6.M0(2131745901, null)));
                    }
                }
                aff x = aff.x(s8dVar2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = pm.s0(s8dVar2.first_name, s8dVar2.last_name, trim);
                    String p = iif.p(s8dVar2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = pm.s0(c50.i("@", p), null, "@".concat(trim));
                    }
                    i2 = i4;
                    x.G = new av6(s8dVar2, x.m, x.n, (byte) 24);
                } else {
                    i2 = i4;
                }
                arrayList.add(x);
                i8++;
                i4 = i2;
            }
            int i10 = i4;
            if (this.P) {
                if (i8 == 0) {
                    arrayList.add(aff.F(pm.M(f)));
                    kgfVar.V();
                }
                if (this.H != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i11 = i10; i11 < i; i11++) {
                    arrayList.add(aff.q((-1) - i11, 18));
                }
            }
            if (i8 > 0 || this.P) {
                kgfVar.U();
            }
            if (!this.P && i8 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                String M0 = rf6.M0(2131745330, null);
                Object[] objArr = new Object[1];
                objArr[i10] = lowerCase;
                arrayList.add(a22.i(rf6.a0(null, null, 2131742410, objArr), M0));
            }
        }
    }

    @Override
    public final CharSequence f0() {
        int i;
        if (this.e == null) {
            i = 2131742405;
        } else {
            i = 2131742303;
        }
        return rf6.M0(i, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        Object obj = affVar.H;
        if (obj instanceof s8d) {
            s8d s8dVar = (s8d) obj;
            int i = this.currentAccount;
            wi7.c0(i).a.b(new vn0(i, s8dVar.id, (byte) 2));
            pm.x1(this.R);
            t0(s8dVar, null);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void m0(String str) {
        String s0 = s0(str);
        if (!this.isFinished && this.R != null && s0 != null) {
            if (s0.startsWith("@")) {
                int i = this.currentAccount;
                gg7.w1(i).e2().A(s0.substring(1), null, new xr0(i, new j3g(this, (byte) 1), (byte) 6));
                return;
            }
            this.R.setText(s0);
            n7 n7Var = this.R;
            n7Var.setSelection(n7Var.length());
            pm.x1(this.R);
            t0(null, s0);
        }
    }

    public final void n0(int i, String str) {
        this.O = null;
        int i2 = this.currentAccount;
        xr0 xr0Var = new xr0(this, i, (byte) 7);
        ?? tLMethod = new TLMethod();
        tLMethod.endpoint = "/api/v3/dns/records";
        tLMethod.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new mc((byte) 0), new ye2(str, xr0Var, (byte) 22), gg7.w1(i2).x3, 0);
    }

    public final void o0(c cVar, s8d s8dVar, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.d0.setLoading(false);
        if (wallettransaction != null && c.b(this.f, cVar.A())) {
            if (s8dVar != null) {
                ?? tLObject = new TLObject();
                tLObject.user_id = s8dVar.id;
                tLObject.address = str;
                wallettransaction.peer = tLObject;
            }
            wzf.V0(getParentActivity(), this.currentAccount, wallettransaction, new cw1(this, cVar, s8dVar, str, (byte) 2), new j2b(this, (byte) 17), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        j41 b0 = j41.b0(this);
        if (str2 == null) {
            str2 = rf6.M0(2131742578, null);
        }
        b0.g0(str2, false);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        l49 l49Var = this.h0;
        if (l49Var != null) {
            if (z) {
                l49Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        l49 l49Var = this.h0;
        if (l49Var != null) {
            l49Var.g();
            pm.F2(this.h0);
            this.h0 = null;
        }
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        TextView textView = this.S;
        if (textView != null) {
            textView.animate().cancel();
        }
        ImageView imageView = this.T;
        if (imageView != null) {
            imageView.animate().cancel();
        }
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
        }
        getNotificationCenter().n(this.M, ws7.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            pm.r(runnable);
        }
        u65 u65Var = this.n;
        if (u65Var != null) {
            u65Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        v0();
    }

    @Override
    public final qbg onInsetsInternal(View view, qbg qbgVar) {
        this.f0 = qbgVar.a.f(8).d;
        return super.onInsetsInternal(view, qbgVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        l49 l49Var = this.h0;
        if (l49Var != null) {
            l49Var.g();
            pm.F2(this.h0);
            this.h0 = null;
        }
        super.onPause();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                p0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = pm.X2(rf6.M0(2131746034, null));
            alertDialog$Builder.j(rf6.M0(2131746832, null), new h3g(this));
            alertDialog$Builder.g(rf6.M0(2131751695, null), null);
            int i2 = ave.F5;
            alertDialog$Builder.l(2131624137, 72, ave.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            j29 j29Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(j29Var);
            this.X.addPrimaryClipChangedListener(j29Var);
        }
        r0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(ave.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{ave.q1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                ave.B1(getThemedColor(ave.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        pm.F2(this.navigationBarFadeView);
        this.navigationBarFadeView = null;
        v0();
    }

    public final void p0() {
        if (getParentActivity() != null && this.h0 == null && this.T != null) {
            pm.x1(this.R);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.h0 = l49.k(this, this.T, new vb((byte) 15), new j3g(this, (byte) 0), new k3g(this, (byte) 0));
            }
        }
    }

    public final void q0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (!TextUtils.isEmpty(str) && this.y == null && this.H == null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = getMessagesController().N;
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                qub qubVar = (qub) obj;
                if (qubVar != null && qubVar.id > 0) {
                    s8d b2 = getMessagesController().b2(Long.valueOf(qubVar.id));
                    if (l0(b2) && (((r = iif.r(b2)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = iif.p(b2)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                        if (hashSet.add(Long.valueOf(b2.id))) {
                            arrayList.add(b2);
                        }
                    }
                }
            }
            ArrayList arrayList3 = this.x.e;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TLObject tLObject = (TLObject) obj2;
                if (tLObject instanceof s8d) {
                    s8d s8dVar = (s8d) tLObject;
                    if (l0(s8dVar) && hashSet.add(Long.valueOf(s8dVar.id))) {
                        arrayList.add(s8dVar);
                    }
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
                return;
            }
            return;
        }
        za zaVar2 = this.a;
        if (zaVar2 != null) {
            zaVar2.j3.O(true);
        }
    }

    public final void r0(boolean z) {
        if (!this.r && this.R != null && this.T != null) {
            ClipboardManager clipboardManager = this.X;
            if (clipboardManager != null) {
                this.W = clipboardManager.hasPrimaryClip();
            } else {
                this.W = false;
            }
            w0(z);
        }
    }

    public final void t0(s8d s8dVar, String str) {
        String str2;
        e3g e3gVar;
        if (this.e == null) {
            if (s8dVar != null) {
                e3gVar = new e3g(s8dVar);
            } else {
                e3g e3gVar2 = new e3g(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.H;
                } else {
                    str2 = null;
                }
                e3gVar2.I0(str2);
                e3gVar = e3gVar2;
            }
            presentFragment(e3gVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.d0.setLoading(true);
            c F = c.F(this.currentAccount);
            av6 av6Var = new av6(this, F, s8dVar, (byte) 25);
            if (s8dVar != null) {
                F.p0(s8dVar, new cd7(this, av6Var, (byte) 23));
            } else {
                av6Var.a(str);
            }
        }
    }

    public final void u0(wud wudVar) {
        this.e = wudVar;
        this.f = c.F(this.currentAccount).A();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        int max = Math.max(0, this.f0 - this.e0);
        za zaVar = this.a;
        if (zaVar != null) {
            xh0.i(zaVar, getSimpleGlassTopInset(), this.e0, a.getCurrentActionBarHeight(), pm.M(68.0f) + max);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.setPadding(pm.M(14.0f), pm.M(10.0f), pm.M(14.0f), pm.M(10.0f) + this.e0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z.getLayoutParams();
            layoutParams.height = pm.M(68.0f) + this.e0;
            this.Z.setLayoutParams(layoutParams);
            if (this.g0 != max) {
                this.Z.animate().cancel();
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(t43.h).start();
                this.g0 = max;
            }
        }
    }

    public final void w0(boolean z) {
        boolean z2;
        float f;
        int M;
        if (this.T != null) {
            boolean z3 = true;
            if (this.R.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 || !this.W) {
                z3 = false;
            }
            if (this.U != z3 || !z) {
                this.U = z3;
                k0(this.S, z3, z);
            }
            if (this.V != z2 || !z) {
                this.V = z2;
                k0(this.T, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.R.getLayoutParams();
            if (this.U) {
                this.S.measure(0, 0);
                M = this.S.getMeasuredWidth() + pm.M(70.0f);
            } else {
                if (this.V) {
                    f = 60.0f;
                } else {
                    f = 8.0f;
                }
                M = pm.M(f);
            }
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
