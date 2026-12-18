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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class nfd extends msc {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public ylb Q;
    public n7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public f71 d0;
    public TL_wallet.nftItem e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public jf9 h0;
    public cp4 n;
    public boolean r;
    public ica x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final iz2 M = new iz2(this, (byte) 6);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final kd9 Y = new kd9(this, (byte) 1);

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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(i83.h).withEndAction(new lb8((byte) 26, view, z)).start();
    }

    public static boolean l0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !muc.z(user) && !muc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String s0(String str) {
        Uri v1 = vbd.v1(str);
        if ("ton".equalsIgnoreCase(v1.getScheme())) {
            if ("transfer".equalsIgnoreCase(v1.getAuthority()) && v1.getPathSegments().size() == 1) {
                String str2 = v1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!vbd.F0(v1)) {
            return null;
        } else {
            String w1 = vbd.w1(v1);
            if (w1 != null) {
                return "@".concat(w1);
            }
            String queryParameter = v1.getQueryParameter("to");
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
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setPadding(0, 0, 0, cm.M(68.0f));
        this.a.setClipToPadding(false);
        za zaVar = this.a;
        zaVar.k3.r = false;
        zaVar.l(new kgb(this, (byte) 16));
        ylb ylbVar = new ylb((byte) 10, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.R = n7Var;
        m7c.X(n7Var, j6c.A6, getResourceProvider());
        n7 n7Var2 = this.R;
        i7c K = m7c.K(0.72f, j6c.B6);
        m7c.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        boolean z = true;
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(on6.M0(2131742714, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        ylbVar.addView(this.R, zdf.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(on6.M0(2131742551, null));
        TextView textView2 = this.S;
        int i = j6c.h6;
        m7c.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(cm.o());
        this.S.setGravity(17);
        int p1 = j6c.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = cm.M(16.0f);
        int p12 = j6c.p1(0.18f, getThemedColor(i));
        m7c.R(textView3, j6c.g0(M, M, M, M, p1, p12, p12), m7c.K(0.1f, i), m7c.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new ifd(this, (byte) 2));
        nkf.b(this.S, 0.04f, 1.2f);
        ylbVar.addView(this.S, zdf.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new xr6(this, (byte) 29));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(2131232708);
        m7c.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        m7c.R(this.T, j6c.c0(j6c.p1(0.12f, getThemedColor(i)), 1, -1), null, m7c.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(on6.M0(2131742522, null));
        this.T.setOnClickListener(new ifd(this, (byte) 3));
        ylbVar.addView(this.T, zdf.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        r0(false);
        this.Q = ylbVar;
        ica icaVar = new ica(true);
        this.x = icaVar;
        icaVar.a = new zzb(this, (byte) 5);
        getNotificationCenter().b(this.M, v18.U0);
        l47.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        sr7.a0(i2).a.b(new cu(i2, 0, new lfd(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(cm.M(14.0f), cm.M(10.0f), cm.M(14.0f), cm.M(10.0f));
        int themedColor = getThemedColor(j6c.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, themedColor), themedColor, themedColor}));
        f71 f71Var = new f71(getResourceProvider(), context, true);
        f71Var.setRoundRadius(24);
        this.d0 = f71Var;
        f71Var.setText(on6.M0(2131742670, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new ifd(this, (byte) 1));
        f71 f71Var2 = this.d0;
        if (f71Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            f71Var2.setEnabled(z);
        }
        this.Z.addView(this.d0, zdf.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.Z, zdf.e(-1, 68, 87));
        v0();
        this.a.k3.O(false);
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
        float f;
        ArrayList arrayList2;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (this.Q != null) {
            arrayList.add(zqc.F(cm.M(4.0f)));
            kscVar.V();
            arrayList.add(zqc.v(on6.M0(2131742535, null)));
            ylb ylbVar = this.Q;
            zqc zqcVar = new zqc(-1);
            zqcVar.c = ylbVar;
            zqcVar.A = 50;
            arrayList.add(zqcVar);
            kscVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(j6c.c0(getThemedColor(j6c.c6), 2, -1));
                    boolean z = on6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable H = j6c.H(cm.M(46.0f), getThemedColor(j6c.xi));
                    this.b0 = H;
                    imageView.setImageDrawable(new pq2(H, getParentActivity().getResources().getDrawable(2131231841).mutate()));
                    int i3 = i2 | 16;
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
                    frameLayout.addView(imageView, zdf.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    nk4.u(16.0f, 2131742614, 1, textView, null);
                    m7c.X(textView, j6c.A6, getResourceProvider());
                    textView.setTypeface(cm.o());
                    textView.setSingleLine();
                    textView.setGravity(i2);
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
                    frameLayout.addView(textView, zdf.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    m7c.X(this.L, j6c.s6, getResourceProvider());
                    this.L.setSingleLine();
                    this.L.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.L.setGravity(i2);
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
                    frameLayout.addView(textView3, zdf.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new ifd(this, (byte) 0));
                    this.K = frameLayout;
                }
                TextView textView4 = this.J;
                String str = this.H;
                if (str == null) {
                    str = on6.M0(2131742614, null);
                }
                textView4.setText(str);
                this.L.setText(this.y);
                arrayList.add(zqc.F(cm.M(12.0f)));
                kscVar.V();
                FrameLayout frameLayout2 = this.K;
                zqc zqcVar2 = new zqc(-1);
                zqcVar2.c = frameLayout2;
                zqcVar2.A = 60;
                arrayList.add(zqcVar2);
                kscVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = l47.d0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    float f9 = f8;
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (l0(X1) && hashSet.add(Long.valueOf(X1.id))) {
                        arrayList2.add(X1);
                    }
                    f8 = f9;
                }
                f = f8;
                ArrayList arrayList4 = this.s;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList4.get(i5);
                    i5++;
                    TLRPC.User user = (TLRPC.User) obj2;
                    if (hashSet.add(Long.valueOf(user.id))) {
                        arrayList2.add(user);
                    }
                }
            } else {
                f = 12.0f;
                arrayList2 = this.w;
            }
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList2.get(i7);
                i7++;
                TLRPC.User user2 = (TLRPC.User) obj3;
                if (i6 == 0) {
                    arrayList.add(zqc.F(cm.M(f)));
                    kscVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(zqc.v(on6.M0(2131745976, null)));
                    }
                }
                zqc x = zqc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = cm.s0(user2.first_name, user2.last_name, trim);
                    String p = muc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = cm.s0(y40.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new a08(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.P) {
                if (i6 == 0) {
                    arrayList.add(zqc.F(cm.M(f)));
                    kscVar.V();
                }
                if (this.H != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(zqc.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.P) {
                kscVar.U();
            }
            if (!this.P && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(l42.i(on6.a0(null, null, 2131742520, lowerCase), on6.M0(2131745405, null)));
            }
        }
    }

    @Override
    public final CharSequence h0() {
        int i;
        if (this.e == null) {
            i = 2131742515;
        } else {
            i = 2131742413;
        }
        return on6.M0(i, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            sr7.a0(i).a.b(new bo0(i, user.id, (byte) 2));
            cm.w1(this.R);
            t0(null, user);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void m0(String str) {
        String s0 = s0(str);
        if (!this.isFinished && this.R != null && s0 != null) {
            if (s0.startsWith("@")) {
                int i = this.currentAccount;
                ep7.s1(i).a2().a(s0.substring(1), null, new is0(i, new jfd(this, (byte) 1), (byte) 7));
                return;
            }
            this.R.setText(s0);
            n7 n7Var = this.R;
            n7Var.setSelection(n7Var.length());
            cm.w1(this.R);
            t0(s0, null);
        }
    }

    public final void n0(int i, String str) {
        this.O = null;
        int i2 = this.currentAccount;
        is0 is0Var = new is0(this, i, (byte) 8);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new ai2(str, is0Var, (byte) 20), ep7.s1(i2).x3, 0);
    }

    public final void o0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.d0.setLoading(false);
        if (wallettransaction != null && c.b(this.f, cVar.y())) {
            if (user != null) {
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                wallettransactionpeeruser.user_id = user.id;
                wallettransactionpeeruser.address = str;
                wallettransaction.peer = wallettransactionpeeruser;
            }
            vbd.T0(getParentActivity(), this.currentAccount, wallettransaction, new ey1(this, cVar, user, str, (byte) 2), new bhb(this, (byte) 17), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        d51 b0 = d51.b0(this);
        if (str2 == null) {
            str2 = on6.M0(2131742688, null);
        }
        b0.f0(str2, false);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        jf9 jf9Var = this.h0;
        if (jf9Var != null) {
            if (z) {
                jf9Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        jf9 jf9Var = this.h0;
        if (jf9Var != null) {
            jf9Var.g();
            cm.E2(this.h0);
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
        getNotificationCenter().n(this.M, v18.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            cm.r(runnable);
        }
        cp4 cp4Var = this.n;
        if (cp4Var != null) {
            cp4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        v0();
    }

    @Override
    public final cod onInsetsInternal(View view, cod codVar) {
        this.f0 = codVar.a.f(8).d;
        return super.onInsetsInternal(view, codVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        jf9 jf9Var = this.h0;
        if (jf9Var != null) {
            jf9Var.g();
            cm.E2(this.h0);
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
            alertDialog$Builder.a.X = cm.V2(on6.M0(2131746109, null));
            alertDialog$Builder.j(on6.M0(2131746906, null), new lfd(this));
            alertDialog$Builder.g(on6.M0(2131751731, null), null);
            int i2 = j6c.F5;
            alertDialog$Builder.l(2131624136, 72, j6c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            kd9 kd9Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(kd9Var);
            this.X.addPrimaryClipChangedListener(kd9Var);
        }
        r0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(j6c.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{j6c.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                j6c.A1(getThemedColor(j6c.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0() {
        if (getParentActivity() != null && this.h0 == null && this.T != null) {
            cm.w1(this.R);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.h0 = jf9.k(this, this.T, new vb((byte) 15), new jfd(this, (byte) 0), new kfd(this, (byte) 0));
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
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                if (dialog != null && dialog.id > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(dialog.id));
                    if (l0(X1) && (((r = muc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = muc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                        if (hashSet.add(Long.valueOf(X1.id))) {
                            arrayList.add(X1);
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
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (l0(user) && hashSet.add(Long.valueOf(user.id))) {
                        arrayList.add(user);
                    }
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.k3.O(true);
                return;
            }
            return;
        }
        za zaVar2 = this.a;
        if (zaVar2 != null) {
            zaVar2.k3.O(true);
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

    public final void t0(String str, TLRPC.User user) {
        String str2;
        ffd ffdVar;
        if (this.e == null) {
            if (user != null) {
                ffdVar = new ffd(user);
            } else {
                ffd ffdVar2 = new ffd(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.H;
                } else {
                    str2 = null;
                }
                ffdVar2.I0(str2);
                ffdVar = ffdVar2;
            }
            presentFragment(ffdVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.d0.setLoading(true);
            c D = c.D(this.currentAccount);
            a08 a08Var = new a08(this, D, user, false, (byte) 17);
            if (user != null) {
                D.n0(user, new tm7(this, a08Var, (byte) 20));
            } else {
                a08Var.a(str);
            }
        }
    }

    public final void u0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    public final void v0() {
        int max = Math.max(0, this.f0 - this.e0);
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.setPadding(0, 0, 0, cm.M(68.0f) + this.e0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.setPadding(cm.M(14.0f), cm.M(10.0f), cm.M(14.0f), cm.M(10.0f) + this.e0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z.getLayoutParams();
            layoutParams.height = cm.M(68.0f) + this.e0;
            this.Z.setLayoutParams(layoutParams);
            if (this.g0 != max) {
                this.Z.animate().cancel();
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(i83.h).start();
                this.g0 = max;
            }
        }
    }

    public final void w0(boolean z) {
        boolean z2;
        float f;
        if (this.T != null) {
            boolean z3 = false;
            if (this.R.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && this.W) {
                z3 = true;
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
                f = 128.0f;
            } else if (this.V) {
                f = 60.0f;
            } else {
                f = 8.0f;
            }
            int M = cm.M(f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
