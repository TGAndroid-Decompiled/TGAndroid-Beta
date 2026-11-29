package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class jk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ie A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder S2 = hm.S2(nd6.M0(2131746999, null));
        ie ieVar = alertDialog$Builder.a;
        ieVar.U = S2;
        int i = brb.L5;
        alertDialog$Builder.l(2131624120, 72, brb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(nd6.M0(2131746995, null), new pf(activity, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        return ieVar;
    }

    public static ie B(Activity activity, boolean z, TLRPC.User user, hh7 hh7Var, wqb wqbVar) {
        int i;
        int i2;
        int w0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {nd6.M0(2131745313, null), nd6.M0(2131745312, null), nd6.M0(2131745311, null), nd6.M0(2131745310, null)};
        LinearLayout m = ht2.m(activity, 1);
        m.setPadding(0, 0, 0, hm.L(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(nd6.M0(2131748566, null));
        } else if (user != null) {
            textView.setText(nd6.a0(null, null, 2131748563, nec.k(user, true)));
        } else {
            textView.setText(nd6.M0(2131748564, null));
        }
        asb.X(textView, brb.j5, wqbVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (nd6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        m.addView(textView, dve.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            y49 y49Var = new y49(activity, wqbVar);
            y49Var.d = (byte) 42;
            y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            y49Var.setTag(Integer.valueOf(i5));
            a(y49Var, brb.g7, brb.E5, wqbVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            y49Var.b(str, z2);
            m.addView(y49Var);
            y49Var.setOnClickListener(new ng(iArr, m));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        ie ieVar = alertDialog$Builder.a;
        if (z) {
            ieVar.S = nd6.M0(2131748565, null);
        } else {
            int i6 = brb.L5;
            if (wqbVar != null) {
                w0 = wqbVar.f(i6);
            } else {
                w0 = brb.w0(null, i6, false);
            }
            ieVar.c0 = new iha(activity, 0);
            ieVar.d0 = w0;
            ieVar.e0 = -1;
            if (wqbVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(nd6.M0(2131745155, null), new o(iArr, hh7Var, (byte) 7));
        alertDialog$Builder.h(nd6.M0(2131752538, null), null);
        return ieVar;
    }

    public static my0 C(final long j, final long j2, final wqb wqbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        my0 i = um8.i(eVar.getParentActivity(), false, 1, wqbVar);
        i.P = nd6.M0(2131747619, null);
        i.Q = true;
        CharSequence[] charSequenceArr = {nd6.a0("MuteFor", null, 2131748034, nd6.G(1, "Hours", new Object[0])), nd6.a0("MuteFor", null, 2131748034, nd6.G(8, "Hours", new Object[0])), nd6.a0("MuteFor", null, 2131748034, nd6.G(2, "Days", new Object[0])), nd6.M0(2131748035, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                nr7.n(aec.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (d41.a(eVar2)) {
                    d41.z(eVar2, i3, 0, wqbVar).j();
                }
            }
        };
        i.M = charSequenceArr;
        i.L = onClickListener;
        return i;
    }

    public static void D(Context context, wqb wqbVar, hk hkVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = brb.j5;
        if (wqbVar != null) {
            w0 = wqbVar.f(i);
            w02 = wqbVar.f(brb.h5);
            wqbVar.f(brb.Aj);
            wqbVar.f(brb.Ej);
            wqbVar.f(brb.E8);
            wqbVar.f(brb.G8);
            wqbVar.f(brb.i6);
            w03 = wqbVar.f(brb.Ji);
            w04 = wqbVar.f(brb.Fi);
            w05 = wqbVar.f(brb.Hi);
        } else {
            w0 = brb.w0(null, i, false);
            w02 = brb.w0(null, brb.h5, false);
            brb.w0(null, brb.Aj, false);
            brb.w0(null, brb.Ej, false);
            brb.w0(null, brb.E8, false);
            brb.w0(null, brb.G8, false);
            brb.w0(null, brb.i6, false);
            w03 = brb.w0(null, brb.Ji, false);
            w04 = brb.w0(null, brb.Fi, false);
            w05 = brb.w0(null, brb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        jcd jcdVar = new jcd(context, wqbVar);
        Object obj = jcdVar.b;
        ((my0) obj).w0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        wj wjVar = new wj(context, wqbVar, iArr);
        wjVar.setMinValue(0);
        wjVar.setMaxValue(20);
        wjVar.setTextColor(w0);
        wjVar.setValue(0);
        wjVar.setFormatter(new ph(iArr, (byte) 1));
        rj rjVar = new rj(context, wjVar, (byte) 1);
        rjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        rjVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131748032, null));
        textView.setTextColor(w0);
        ht2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        rjVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        xb xbVar = new xb(context, (byte) 6);
        linearLayout.addView(wjVar, dve.l(1.0f, 0, 270));
        wjVar.setOnValueChangedListener(new bh((byte) 18));
        xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hm.o());
        int L = hm.L(8.0f);
        xbVar.setBackgroundDrawable(brb.i0(L, L, L, L, i2, i3, i3));
        xbVar.setText(nd6.M0(2131753827, null));
        rjVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new ch(iArr, wjVar, hkVar, jcdVar, (byte) 2));
        my0 my0Var = (my0) obj;
        my0Var.O = rjVar;
        my0Var.show();
        my0Var.t0(w02);
        my0Var.K(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = str;
        HashMap hashMap = new HashMap();
        int i = brb.L5;
        hashMap.put("info1", Integer.valueOf(brb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(brb.w0(null, i, false)));
        alertDialog$Builder.l(2131624108, 52, brb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        ieVar.X = true;
        alertDialog$Builder.j(nd6.M0(2131751974, null), null);
        ieVar.U = str2;
        return alertDialog$Builder;
    }

    public static ie F(Activity activity, long j, final long j2, int i, final Runnable runnable, wqb wqbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ye7.t1(aec.t0).X3;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{nd6.M0(2131747575, null), nd6.M0(2131747577, null), nd6.M0(2131747576, null), nd6.M0(2131747578, null), nd6.M0(2131747574, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = nd6.M0(2131747577, null);
                charSequenceArr2[1] = nd6.M0(2131747576, null);
                charSequenceArr2[c] = nd6.M0(2131747578, null);
                charSequenceArr2[3] = nd6.M0(2131747574, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = nd6.M0(2131747577, null);
            charSequenceArr22[1] = nd6.M0(2131747576, null);
            charSequenceArr22[c] = nd6.M0(2131747578, null);
            charSequenceArr22[3] = nd6.M0(2131747574, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = ht2.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, wqbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            y49 y49Var = new y49(activity, wqbVar);
            y49Var.setPadding(hm.L(4.0f), i7, hm.L(4.0f), i7);
            y49Var.setTag(Integer.valueOf(i8));
            a(y49Var, brb.g7, brb.E5, wqbVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            y49Var.b(charSequence, z);
            m.addView(y49Var);
            y49Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i11 = iArr2[0];
                        if (i11 == 0) {
                            i10 = 3;
                        } else if (i11 == 1) {
                            i10 = 4;
                        } else if (i11 == 2) {
                            i10 = 5;
                        } else if (i11 != 3) {
                            i10 = 1;
                        }
                        edit.putInt("priority_" + j4, i10);
                        nr7.n(aec.t0).f(j4, j2);
                    } else {
                        int i12 = iArr2[0];
                        if (i12 == 0) {
                            i9 = 4;
                        } else if (i12 == 1) {
                            i9 = 5;
                        } else if (i12 == 2) {
                            i9 = 0;
                        } else {
                            i9 = 1;
                        }
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        nr7.n(aec.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = nd6.M0(2131747601, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(nd6.M0(2131752538, null), null);
        return ieVar;
    }

    public static void G(int i, long j, f73 f73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            nh nhVar = new nh(i, j, f73Var, context, photo);
            my0 my0Var = new my0(1, (wqb) f73Var, context, true);
            my0Var.J();
            my0Var.P = nd6.M0(2131745907, null);
            my0Var.Q = true;
            oh ohVar = new oh(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, f73Var, nhVar, (byte) 0);
            my0Var.M = new CharSequence[]{nd6.M0(2131745916, null), nd6.M0(2131745922, null), nd6.M0(2131745915, null), nd6.M0(2131745924, null), nd6.M0(2131745921, null), nd6.M0(2131745919, null), nd6.M0(2131745918, null), nd6.M0(2131745920, null)};
            my0Var.N = new int[]{2131232101, 2131232341, 2131232344, 2131232074, 2131232340, 2131232343, 2131232345, 2131232342};
            my0Var.L = ohVar;
            my0Var.show();
        }
    }

    public static jcd H(final Context context, final long j, long j2, int i, boolean z, final hk hkVar, Runnable runnable, gk gkVar, wqb wqbVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        aj ajVar;
        ViewGroup viewGroup2;
        boolean[] zArr;
        r7 r7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        rb7 rb7Var;
        int[] iArr2;
        final dj djVar;
        r7 r7Var2;
        int i2;
        View view;
        int i3;
        String[] strArr2;
        q49 q49Var;
        rb7 rb7Var2;
        ?? r4;
        int i4;
        final my0 my0Var;
        TLRPC.User Y1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = aec.h(aec.t0).e();
        final jcd jcdVar = new jcd(context, wqbVar);
        Object obj2 = jcdVar.b;
        ((my0) obj2).w0 = false;
        final ns7 ns7Var = new ns7(context, wqbVar);
        int i5 = gkVar.a;
        int i6 = gkVar.c;
        int i7 = gkVar.b;
        ns7Var.setTextColor(i5);
        ns7Var.setTextOffset(hm.L(10.0f));
        ns7Var.setItemCount(5);
        final ?? ns7Var2 = new ns7(context, wqbVar);
        ns7Var2.setWrapSelectorWheel(true);
        ns7Var2.setAllItemsCount(24);
        ns7Var2.setItemCount(5);
        ns7Var2.setTextColor(i5);
        ns7Var2.setTextOffset(-hm.L(10.0f));
        final ?? ns7Var3 = new ns7(context, wqbVar);
        ns7Var3.setWrapSelectorWheel(true);
        ns7Var3.setAllItemsCount(60);
        ns7Var3.setItemCount(5);
        ns7Var3.setTextColor(i5);
        ns7Var3.setTextOffset(-hm.L(34.0f));
        ViewGroup frameLayout2 = new FrameLayout(context);
        aj ajVar2 = new aj(context, ns7Var, ns7Var2, ns7Var3, (byte) 1);
        ajVar2.setClipToPadding(false);
        ajVar2.setClipChildren(false);
        ajVar2.setOrientation(1);
        frameLayout2.addView(ajVar2, dve.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        ajVar2.addView(frameLayout4, dve.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(nd6.M0(2131745210, null));
        } else {
            r22 = 0;
            textView.setText(nd6.M0(2131745555, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        frameLayout4.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!fh3.D(j) || j == e || (Y1 = ye7.t1(aec.t0).Y1(Long.valueOf(j))) == null || Y1.bot || (userStatus = Y1.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            ajVar = ajVar2;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            r7Var = null;
        } else {
            String k = nec.k(Y1, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            viewGroup = frameLayout2;
            obj = obj2;
            frameLayout = frameLayout3;
            ajVar = ajVar2;
            c = 2;
            zArr = zArr2;
            j3 = e;
            ViewGroup viewGroup3 = frameLayout4;
            r7Var = new r7(context, null, 0, gkVar.a, false, wqbVar);
            context2 = context;
            r7Var.setLongClickEnabled(z2);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(2131231248);
            r7Var.setBackground(brb.f0(i6, 1, -1));
            viewGroup3.addView(r7Var, dve.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var.g(1, nd6.a0(null, null, 2131745546, str));
            r7Var.setContentDescription(nd6.M0(2131754834, null));
            viewGroup2 = viewGroup3;
        }
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, gkVar, (byte) 13));
            r7Var.setDelegate(new jf(hkVar, zArr, jcdVar, (byte) 0));
        }
        ?? imageView = new ImageView(context2);
        q49 q49Var2 = new q49(2131624109, hm.L(24.0f), hm.L(24.0f), true, null);
        q49Var2.E(true);
        q49Var2.h = true;
        q49Var2.start();
        q49Var2.H(40);
        q49Var2.K(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(q49Var2);
        imageView.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(brb.f0(i6, 1, -1));
        viewGroup2.addView(imageView, dve.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final xb xbVar = new xb(context2, (byte) 1);
        linearLayout.addView(ns7Var, dve.l(0.5f, 0, 270));
        ns7Var.setMinValue(0);
        ns7Var.setMaxValue(365);
        ns7Var.setWrapSelectorWheel(false);
        ns7Var.setFormatter(new e((byte) 18));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        ls7 ls7Var = new ls7() {
            @Override
            public final void e(ns7 ns7Var4, int i8) {
                int i9;
                if (j4 == j) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                jk.g(xb.this, null, 0L, 0L, i9, ns7Var, ns7Var2, ns7Var3);
            }
        };
        ns7Var.setOnValueChangedListener(ls7Var);
        ns7Var2.setMinValue(0);
        ns7Var2.setMaxValue(23);
        r7 r7Var3 = r7Var;
        linearLayout.addView(ns7Var2, dve.l(0.2f, 0, 270));
        ns7Var2.setFormatter(new e((byte) 20));
        ns7Var2.setOnValueChangedListener(ls7Var);
        ns7Var3.setMinValue(0);
        ns7Var3.setMaxValue(59);
        ns7Var3.setValue(0);
        ns7Var3.setFormatter(new e((byte) 21));
        linearLayout.addView(ns7Var3, dve.l(0.3f, 0, 270));
        ns7Var3.setOnValueChangedListener(ls7Var);
        if (j2 <= 0 || j2 == 2147483646) {
            calendar = calendar2;
        } else {
            long j5 = 1000 * j2;
            calendar = calendar2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                ns7Var3.setValue(calendar.get(12));
                ns7Var2.setValue(calendar.get(11));
                ns7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(xbVar, null, 0L, 0L, j4 == j ? 1 : 0, ns7Var, ns7Var2, ns7Var3);
        if (ConnectionsManager.getInstance(aec.t0).isTestBackend()) {
            iArr = new int[10];
            iArr[0] = 0;
            iArr[1] = 60;
            iArr[c2] = 300;
            iArr[3] = 86400;
            iArr[4] = 604800;
            iArr[5] = 1209600;
            iArr[6] = 2592000;
            iArr[7] = 7862400;
            iArr[8] = 15724800;
            iArr[9] = 31536000;
            strArr = new String[10];
            strArr[0] = nd6.M0(2131748222, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = nd6.M0(2131748224, null);
            strArr[4] = nd6.M0(2131748221, null);
            strArr[5] = nd6.M0(2131748225, null);
            strArr[6] = nd6.M0(2131748223, null);
            strArr[7] = nd6.M0(2131748227, null);
            strArr[8] = nd6.M0(2131748226, null);
            strArr[9] = nd6.M0(2131748220, null);
            rb7Var = null;
        } else {
            iArr = new int[8];
            iArr[0] = 0;
            iArr[1] = 86400;
            iArr[c2] = 604800;
            iArr[3] = 1209600;
            iArr[4] = 2592000;
            iArr[5] = 7862400;
            iArr[6] = 15724800;
            iArr[7] = 31536000;
            strArr = new String[8];
            rb7Var = null;
            strArr[0] = nd6.M0(2131748222, null);
            strArr[1] = nd6.M0(2131748224, null);
            strArr[c2] = nd6.M0(2131748221, null);
            strArr[3] = nd6.M0(2131748225, null);
            strArr[4] = nd6.M0(2131748223, null);
            strArr[5] = nd6.M0(2131748227, null);
            strArr[6] = nd6.M0(2131748226, null);
            strArr[7] = nd6.M0(2131748220, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            djVar = ns7Var2;
            r7Var2 = r7Var3;
            i2 = i7;
            view = imageView;
            i3 = 0;
            strArr2 = strArr3;
            q49Var = q49Var2;
            rb7Var2 = rb7Var;
            r4 = rb7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int v = brb.v(i2, brb.p1(0.075f, i5));
            int[] iArr4 = iArr;
            int p1 = brb.p1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
            int L = hm.L(14.0f);
            int v2 = brb.v(v, p1);
            textView2.setBackground(brb.i0(L, L, L, L, v, v2, v2));
            textView2.setGravity(17);
            djVar = ns7Var2;
            i3 = 0;
            r7Var2 = r7Var3;
            view = imageView;
            q49Var = q49Var2;
            rb7Var2 = new rb7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            rb7Var2.run();
            frameLayout5.addView(textView2, dve.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ajVar.addView(frameLayout5, dve.o(-1, -2));
            rb7Var = textView2;
            r4 = frameLayout5;
        }
        xbVar.setPadding(hm.L(34.0f), i3, hm.L(34.0f), i3);
        xbVar.setGravity(17);
        xbVar.setTextColor(gkVar.g);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hm.o());
        int i8 = gkVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        xbVar.setBackground(sqb.e(i8, fArr));
        ajVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        xbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i10;
                zArr4[0] = false;
                if (j4 == j) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                ns7 ns7Var4 = ns7Var;
                dj djVar2 = djVar;
                ej ejVar = ns7Var3;
                boolean g = jk.g(null, null, 0L, 0L, i10, ns7Var4, djVar2, ejVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, ns7Var4.getValue());
                calendar4.set(11, djVar2.getValue());
                calendar4.set(12, ejVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z3 = zArr3[0];
                hkVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z3);
                ((my0) jcdVar.b).y0.run();
            }
        });
        my0 my0Var2 = (my0) obj3;
        my0Var2.O = viewGroup;
        my0Var2.show();
        my0Var2.setOnDismissListener(new wg(runnable, zArr4));
        my0Var2.t0(i9);
        my0Var2.K(i9);
        if (rb7Var != null) {
            i4 = 1;
            my0Var = my0Var2;
            rb7Var.setOnClickListener(new yh(frameLayout, wqbVar, my0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, rb7Var2));
        } else {
            i4 = 1;
            my0Var = my0Var2;
        }
        final ei5[] ei5VarArr = new ei5[i4];
        final r7 r7Var4 = r7Var2;
        final q49 q49Var3 = q49Var;
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i10;
                String M0;
                int i11;
                int i12;
                int i13;
                int i14;
                boolean[] zArr5 = zArr3;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                q49 q49Var4 = q49Var3;
                int i15 = q49Var4.b0;
                if (!z3) {
                    if (i15 >= 40) {
                        q49Var4.H(0);
                    }
                    q49Var4.K(40);
                    q49Var4.start();
                } else {
                    if (i15 < 40) {
                        q49Var4.H(40);
                    }
                    q49Var4.K(80);
                    q49Var4.start();
                }
                ei5[] ei5VarArr2 = ei5VarArr;
                ei5 ei5Var = ei5VarArr2[0];
                if (ei5Var != null) {
                    ei5Var.f(true);
                    ei5VarArr2[0] = null;
                }
                ye7 t1 = ye7.t1(aec.t0);
                long j6 = j;
                TLRPC.User Y12 = t1.Y1(Long.valueOf(j6));
                TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-j6));
                ei5 ei5Var2 = new ei5(context, 3);
                ei5VarArr2[0] = ei5Var2;
                ei5Var2.s();
                ei5Var2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                ei5Var2.r(20.0f);
                ei5Var2.t(hm.L(12.0f), hm.L(4.0f), brb.p1(0.25f, -16777216));
                if (de2.V(N0)) {
                    if (zArr5[0]) {
                        i14 = 2131745550;
                    } else {
                        i14 = 2131745554;
                    }
                    M0 = nd6.M0(i14, null);
                } else if (N0 == null && Y12 != null) {
                    if (j6 == j4) {
                        if (zArr5[0]) {
                            i12 = 2131745547;
                        } else {
                            i12 = 2131745551;
                        }
                        M0 = nd6.M0(i12, null);
                    } else {
                        if (zArr5[0]) {
                            i11 = 2131745549;
                        } else {
                            i11 = 2131745553;
                        }
                        M0 = nd6.a0(null, null, i11, nec.l(Y12));
                    }
                } else {
                    if (zArr5[0]) {
                        i10 = 2131745548;
                    } else {
                        i10 = 2131745552;
                    }
                    M0 = nd6.M0(i10, null);
                }
                ei5Var2.u(M0);
                ei5Var2.d = 5000L;
                if (r7Var4 != null) {
                    i13 = 42;
                } else {
                    i13 = -8;
                }
                ei5Var2.o(1.0f, -(i13 + 20));
                ei5Var2.r0 = new uh(ei5Var2, (byte) 0);
                my0 my0Var3 = my0Var;
                my0Var3.b.setClipToPadding(false);
                my0Var3.b.setClipChildren(false);
                my0Var3.b.addView(ei5Var2, dve.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ei5Var2.w();
            }
        });
        return jcdVar;
    }

    public static void I(Context context, long j, hk hkVar) {
        H(context, j, -1L, 0, false, hkVar, null, new gk(null), null);
    }

    public static void J(Context context, long j, hk hkVar, wqb wqbVar) {
        H(context, j, -1L, 0, false, hkVar, null, new gk(wqbVar), wqbVar);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, wqb wqbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        if (str == null) {
            str = nd6.M0(2131689472, null);
        }
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = str;
        ieVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(str3, new te(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ie M(Context context, wqb wqbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = str;
        ieVar.U = charSequence;
        alertDialog$Builder.j(str2, new te(runnable, (byte) 4));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        return ieVar;
    }

    public static m8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view != null) {
            m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            m8Var.setClippingEnabled(true);
            m8Var.setAnimationStyle(2131755192);
            m8Var.setFocusable(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
            m8Var.setInputMethodMode(2);
            m8Var.getContentView().setFocusableInTouchMode(true);
            float f3 = 0.0f;
            View view2 = view;
            float f4 = 0.0f;
            while (view2 != view.getRootView()) {
                f3 += view2.getX();
                f4 += view2.getY();
                view2 = (View) view2.getParent();
                if (view2 == null) {
                    break;
                }
            }
            m8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
            m8Var.b();
            return m8Var;
        }
        return null;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, wqb wqbVar, lh7 lh7Var) {
        View view;
        Activity W = hm.W(context);
        if (W != null) {
            view = W.getCurrentFocus();
        } else {
            view = null;
        }
        ie[] ieVarArr = new ie[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = str;
        ieVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = brb.j5;
        asb.X(editTextBoldCursor, i2, wqbVar);
        asb.D(editTextBoldCursor, brb.Oi, wqbVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(hm.L(16.0f), hm.L(11.0f), hm.L(16.0f), hm.L(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.A(brb.q6, wqbVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new bg(editTextBoldCursor, i, lh7Var, ieVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new gj(i, editTextBoldCursor));
        ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i2, wqbVar)));
        wrb K = asb.K(0.06f, i2);
        editTextBoldCursor.setBackground(b0);
        asb.j(editTextBoldCursor, b0, K, null, wqbVar);
        LinearLayout j = mk9.j(context, 1);
        j.addView((View) editTextBoldCursor, dve.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        ieVar.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new cg((Object) editTextBoldCursor, i, lh7Var, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new e((byte) 19));
        ieVarArr[0] = ieVar;
        if (eVar != null) {
            hm.U2(W, eVar.getClassGuid());
        }
        ie ieVar2 = ieVarArr[0];
        ieVar2.k0 = false;
        ieVar2.setOnDismissListener(new dg(editTextBoldCursor, eVar, W, (byte) 0));
        ieVarArr[0].setOnShowListener(new eg(editTextBoldCursor, (byte) 0));
        ieVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, wqb wqbVar, lh7 lh7Var) {
        O(context, eVar, nd6.M0(2131744424, null), nd6.M0(2131744431, null), nd6.M0(2131744405, null), null, 12, nd6.M0(2131751686, null), wqbVar, lh7Var);
    }

    public static jcd Q(Context context, long j, final hk hkVar, wqb wqbVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int w0 = brb.w0(null, brb.j5, false);
        int w02 = brb.w0(null, brb.h5, false);
        brb.w0(null, brb.Aj, false);
        brb.w0(null, brb.Ej, false);
        brb.w0(null, brb.E8, false);
        brb.w0(null, brb.G8, false);
        int i7 = brb.i6;
        brb.w0(null, i7, false);
        int w03 = brb.w0(null, brb.Ji, false);
        int w04 = brb.w0(null, brb.Fi, false);
        brb.w0(null, brb.Hi, false);
        if (context == null) {
            return null;
        }
        final jcd jcdVar = new jcd(context, wqbVar);
        Object obj = jcdVar.b;
        ((my0) obj).w0 = false;
        final ns7 ns7Var = new ns7(context, wqbVar);
        ns7Var.setTextColor(w0);
        ns7Var.setTextOffset(hm.L(10.0f));
        ns7Var.setItemCount(5);
        final ?? ns7Var2 = new ns7(context, wqbVar);
        ns7Var2.setWrapSelectorWheel(true);
        ns7Var2.setAllItemsCount(24);
        ns7Var2.setItemCount(5);
        ns7Var2.setTextColor(w0);
        ns7Var2.setTextOffset(-hm.L(10.0f));
        final ?? ns7Var3 = new ns7(context, wqbVar);
        ns7Var3.setWrapSelectorWheel(true);
        ns7Var3.setAllItemsCount(60);
        ns7Var3.setItemCount(5);
        ns7Var3.setTextColor(w0);
        ns7Var3.setTextOffset(-hm.L(34.0f));
        aj ajVar = new aj(context, ns7Var, ns7Var2, ns7Var3, (byte) 7);
        ajVar.setOrientation(1);
        LinearLayout j2 = mk9.j(context, 1);
        ajVar.addView(j2, dve.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743995;
        } else {
            i2 = 2131746790;
        }
        textView.setText(nd6.M0(i2, null));
        textView.setTextColor(w0);
        ht2.t(textView, 1, 20.0f);
        j2.addView(textView, dve.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        asb.X(textView2, brb.z6, wqbVar);
        ht2.r(14.0f, 1, 2131746789, textView2, null);
        j2.addView(textView2, dve.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        ut2 ut2Var = ye7.t1(aec.t0).m4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ut2Var.g(timeUnit) << 1;
        final long g2 = ye7.t1(aec.t0).m4.j.g(timeUnit) - 86400;
        final xb xbVar = new xb(context, (byte) 8);
        linearLayout.addView(ns7Var, dve.l(0.5f, 0, 270));
        ns7Var.setMinValue(0);
        ns7Var.setMaxValue(365);
        ns7Var.setWrapSelectorWheel(false);
        ns7Var.setFormatter(new ye(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ls7 ls7Var = new ls7() {
            @Override
            public final void e(ns7 ns7Var4, int i9) {
                jk.g(xb.this, null, g, g2, i3, ns7Var, ns7Var2, ns7Var3);
            }
        };
        ns7Var.setOnValueChangedListener(ls7Var);
        ns7Var2.setMinValue(0);
        ns7Var2.setMaxValue(23);
        linearLayout.addView((View) ns7Var2, dve.l(0.2f, 0, 270));
        ns7Var2.setFormatter(new e((byte) 23));
        ns7Var2.setOnValueChangedListener(ls7Var);
        ns7Var3.setMinValue(0);
        ns7Var3.setMaxValue(59);
        ns7Var3.setValue(0);
        ns7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) ns7Var3, dve.l(0.3f, 0, 270));
        ns7Var3.setOnValueChangedListener(ls7Var);
        if (j > 0 && j != 2147483646) {
            long j3 = 1000 * j;
            i4 = w02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                ns7Var3.setValue(calendar.get(12));
                ns7Var2.setValue(calendar.get(11));
                ns7Var.setValue(timeInMillis);
            }
        } else {
            i4 = w02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(xbVar, null, g, g2, i3, ns7Var, ns7Var2, ns7Var3);
        xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hm.o());
        xbVar.setBackground(sqb.e(w04, 8.0f));
        ajVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        xbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i9;
                ns7 ns7Var4 = ns7Var;
                bk bkVar = ns7Var2;
                ck ckVar = ns7Var3;
                boolean g3 = jk.g(null, null, j4, j5, b, ns7Var4, bkVar, ckVar);
                long epochMilli = LocalDate.now().plusDays(ns7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, bkVar.getValue());
                calendar2.set(12, ckVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                hkVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((my0) jcdVar.b).y0.run();
            }
        });
        s1f.b(xbVar, 0.02f, 1.2f);
        xb xbVar2 = new xb(context, (byte) 9);
        xbVar2.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        xbVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748193;
        } else {
            i6 = 2131746787;
        }
        xbVar2.setText(nd6.M0(i6, null));
        xbVar2.setTextColor(w04);
        xbVar2.setTextSize(1, 14.0f);
        int L = hm.L(8.0f);
        int i10 = brb.d6;
        int w05 = brb.w0(null, i10, false);
        int w06 = brb.w0(null, i5, false);
        hg0 i0 = brb.i0(L, L, L, L, w05, w06, w06);
        wrb M = asb.M(i10);
        wrb M2 = asb.M(i5);
        xbVar2.setBackground(i0);
        asb.j(xbVar2, i0, M, M2, null);
        ajVar.addView(xbVar2, dve.t(-1, 48, 83, 16, 0, 16, 16));
        xbVar2.setOnClickListener(new c0(zArr, hkVar, jcdVar, (byte) 3));
        s1f.b(xbVar2, 0.02f, 1.2f);
        my0 my0Var = (my0) obj;
        my0Var.O = ajVar;
        my0Var.show();
        my0Var.setOnDismissListener(new h5(zArr));
        my0Var.t0(i4);
        my0Var.K(i4);
        return jcdVar;
    }

    public static ie R(e eVar, wqb wqbVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        n86 n86Var = new n86(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(nd6.M0(2131753946, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new vj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        n86Var.setText(spannableString);
        n86Var.setTextSize(1, 16.0f);
        asb.G(n86Var, brb.k5, wqbVar);
        asb.C(n86Var, brb.l5, wqbVar);
        n86Var.setPadding(hm.L(23.0f), 0, hm.L(23.0f), 0);
        n86Var.setMovementMethod(new dm((byte) 0));
        asb.X(n86Var, brb.j5, wqbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, eVar.getParentActivity());
        alertDialog$Builder.n(n86Var);
        String M0 = nd6.M0(2131753947, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.j(nd6.M0(2131753945, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        return ieVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, wqb wqbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        alertDialog$Builder.a.S = nd6.M0(2131748309, null);
        ns7 ns7Var = new ns7(context, null);
        ns7Var.setMinValue(0);
        ns7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            ns7Var.setValue(i);
        } else if (i == 30) {
            ns7Var.setValue(16);
        } else if (i == 60) {
            ns7Var.setValue(17);
        } else if (i == 3600) {
            ns7Var.setValue(18);
        } else if (i == 86400) {
            ns7Var.setValue(19);
        } else if (i == 604800) {
            ns7Var.setValue(20);
        } else if (i == 0) {
            ns7Var.setValue(0);
        }
        ns7Var.setFormatter(new bh((byte) 8));
        alertDialog$Builder.n(ns7Var);
        alertDialog$Builder.g(nd6.M0(2131751287, null), new o(encryptedChat, ns7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, arb arbVar, zqb zqbVar) {
        zqb zqbVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        asb.F(editTextBoldCursor, brb.u5, brb.v5, brb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = nd6.M0(2131747980, null);
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131751686, null), new ou9((byte) 22));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(hm.S2(nd6.M0(2131751047, null)));
        } else {
            textView.setText(nd6.M0(2131751048, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(hm.L(23.0f), hm.L(12.0f), hm.L(23.0f), hm.L(6.0f));
        int i3 = brb.j5;
        asb.X(textView, i3, null);
        linearLayout.addView(textView, dve.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        asb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.A(brb.G6, null);
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, hm.L(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, dve.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new mi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        b10.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        b10.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        b10.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        b10.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        b10.r(16711680, hashMap, "Red", 16711807, "Rose");
        b10.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        b10.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        b10.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        b10.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        b10.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        b10.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        b10.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        b10.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        b10.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        b10.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        b10.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        b10.r(65280, hashMap, "Green", 43115, "Jade");
        b10.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        b10.r(776785, hashMap, "Malachite", 10026904, "Mint");
        b10.r(11394989, hashMap, "Moss", 3234721, "Azure");
        b10.r(255, hashMap, "Blue", 18347, "Cobalt");
        b10.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        b10.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        b10.r(128, hashMap, "Navy", 3101086, "Sapphire");
        b10.r(7788522, hashMap, "Sky", 32896, "Teal");
        b10.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        b10.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        b10.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        b10.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        b10.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        b10.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        b10.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        b10.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        b10.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        b10.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        b10.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        b10.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        b10.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        b10.r(15653316, hashMap, "Almond", 16776656, "Cream");
        b10.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        b10.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        b10.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        b10.r(16777215, hashMap, "White", 8421504, "Gray");
        b10.r(0, hashMap, "Black", 15266260, "Chrome");
        b10.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        b10.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        b10.r(2499381, hashMap, "Steel", 5220413, "Apple");
        b10.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        b10.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (zqbVar == null) {
            zqbVar2 = brb.B0().i(false);
        } else {
            zqbVar2 = zqbVar;
        }
        if (zqbVar2 == null || (i2 = zqbVar2.c) == 0) {
            i2 = hm.q(brb.r0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        int i4 = Integer.MAX_VALUE;
        for (Map.Entry entry : hashMap.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i5 = (red + red2) / 2;
            int i6 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            int i7 = ((green2 << 2) * green2) + ((((i5 + 512) * i6) * i6) >> 8) + ((((767 - i5) * blue2) * blue2) >> 8);
            if (i7 < i4) {
                str2 = (String) entry.getValue();
                i4 = i7;
            }
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = ow6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        eg egVar = new eg(editTextBoldCursor, (byte) 2);
        ie ieVar = alertDialog$Builder.a;
        ieVar.setOnShowListener(egVar);
        eVar.showDialog(ieVar);
        editTextBoldCursor.requestFocus();
        ieVar.c(-1).setOnClickListener(new ni(eVar, editTextBoldCursor, zqbVar, arbVar, ieVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, rfc rfcVar) {
        if (activity == null) {
            return;
        }
        int w0 = brb.w0(null, brb.j5, false);
        int w02 = brb.w0(null, brb.h5, false);
        brb.w0(null, brb.Aj, false);
        brb.w0(null, brb.Ej, false);
        brb.w0(null, brb.E8, false);
        brb.w0(null, brb.G8, false);
        brb.w0(null, brb.i6, false);
        brb.w0(null, brb.Ji, false);
        brb.w0(null, brb.Fi, false);
        brb.w0(null, brb.Hi, false);
        my0 i4 = um8.i(activity, false, 1, null);
        i4.w0 = false;
        ?? ns7Var = new ns7(activity, null);
        aj ajVar = new aj(activity, ns7Var);
        ajVar.setOrientation(0);
        ajVar.setWeightSum(1.0f);
        ns7Var.setAllItemsCount(24);
        ns7Var.setItemCount(5);
        ns7Var.setTextColor(w0);
        ns7Var.setGravity(5);
        ns7Var.setTextOffset(-hm.L(12.0f));
        ?? ns7Var2 = new ns7(activity, null);
        ns7Var2.setWrapSelectorWheel(true);
        ns7Var2.setAllItemsCount(60);
        ns7Var2.setItemCount(5);
        ns7Var2.setTextColor(w0);
        ns7Var2.setGravity(3);
        ns7Var2.setTextOffset(hm.L(12.0f));
        final jh jhVar = new jh(i2, i3, (zi) ns7Var, (bj) ns7Var2, i, ajVar);
        ajVar.addView((View) ns7Var, dve.l(0.5f, 0, 270));
        ns7Var.setFormatter(new bh((byte) 9));
        ns7Var.setOnValueChangedListener(new ls7() {
            @Override
            public final void e(ns7 ns7Var3, int i5) {
                byte b = r2;
                jh jhVar2 = jhVar;
                switch (b) {
                    case 0:
                        jhVar2.a(Boolean.TRUE);
                        return;
                    default:
                        jhVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        ajVar.addView((View) ns7Var2, dve.l(0.5f, 0, 270));
        ns7Var2.setFormatter(new bh((byte) 10));
        ns7Var2.setOnValueChangedListener(new ls7() {
            @Override
            public final void e(ns7 ns7Var3, int i5) {
                byte b = r2;
                jh jhVar2 = jhVar;
                switch (b) {
                    case 0:
                        jhVar2.a(Boolean.TRUE);
                        return;
                    default:
                        jhVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        jhVar.a(Boolean.FALSE);
        cj cjVar = new cj(activity, ns7Var, ns7Var2);
        cjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        cjVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
        cjVar.addView(ajVar, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        c61 c61Var = new c61(null, activity, true);
        c61Var.setRoundRadius(24);
        c61Var.i(nd6.M0(2131745368, null), false, true);
        c61Var.setOnClickListener(new g5(r1, (byte) 1));
        cjVar.addView(c61Var, dve.t(-1, 48, 0, 16, 12, 16, 12));
        i4.O = cjVar;
        i4.show();
        i4.setOnDismissListener(new dg(rfcVar, ns7Var, ns7Var2, (byte) 1));
        i4.t0(w02);
        i4.K(w02);
        my0[] my0VarArr = {i4};
    }

    public static ie V(Activity activity, final long j, final long j2, String str, final Runnable runnable, wqb wqbVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = ye7.t1(aec.t0).X3;
        boolean z2 = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{nd6.M0(2131743236, null), nd6.M0(2131745062, null), nd6.M0(2131748445, null), nd6.M0(2131743235, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{nd6.M0(2131743235, null), nd6.M0(2131743236, null), nd6.M0(2131745062, null), nd6.M0(2131748445, null), nd6.M0(2131747516, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = ht2.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            y49 y49Var = new y49(activity, wqbVar);
            y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            y49Var.setTag(Integer.valueOf(i3));
            a(y49Var, brb.g7, brb.E5, wqbVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            y49Var.b(str3, z);
            m.addView(y49Var);
            y49Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
                    long j3 = j;
                    int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    String str4 = str2;
                    if (i4 != 0) {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str4, 0);
                        } else if (i5 == 1) {
                            edit.putInt(str4, 1);
                        } else if (i5 == 2) {
                            edit.putInt(str4, 3);
                        } else if (i5 == 3) {
                            edit.putInt(str4, 2);
                        }
                        nr7.n(aec.t0).f(j3, j2);
                    } else {
                        int i6 = iArr2[0];
                        if (i6 == 0) {
                            edit.putInt(str4, 2);
                        } else if (i6 == 1) {
                            edit.putInt(str4, 0);
                        } else if (i6 == 2) {
                            edit.putInt(str4, 1);
                        } else if (i6 == 3) {
                            edit.putInt(str4, 3);
                        } else if (i6 == 4) {
                            edit.putInt(str4, 4);
                        }
                        if (str4.equals("vibrate_channel")) {
                            nr7.n(aec.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            nr7.n(aec.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = aec.t0;
                            if (equals) {
                                nr7.n(i7).g(4);
                            } else {
                                nr7.n(i7).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z2 = true;
        }
        String M0 = nd6.M0(2131743237, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(nd6.M0(2131752538, null), null);
        return ieVar;
    }

    public static ie W(Context context, wqb wqbVar, String[] strArr, int i, String str, String str2, uu2 uu2Var) {
        wqb wqbVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    wqbVar2 = wqbVar;
                    z = true;
                    break;
                }
            }
        }
        wqbVar2 = wqbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, context);
        int i3 = brb.L5;
        alertDialog$Builder.l(i, 72, brb.w0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder S2 = hm.S2(str);
        ie ieVar = alertDialog$Builder.a;
        ieVar.U = S2;
        if (z) {
            i2 = 2131746995;
        } else {
            i2 = 2131752858;
        }
        alertDialog$Builder.j(nd6.M0(i2, null), new ah(z, context, atomicBoolean, uu2Var, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131752853, null), new o(atomicBoolean, uu2Var, (byte) 6));
        ieVar.setOnDismissListener(new hg(atomicBoolean, uu2Var, (byte) 1));
        return ieVar;
    }

    public static void X(int i, long j, int i2, rfc rfcVar) {
        Y(i, j, i2, rfcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.rfc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk.Y(int, long, int, rfc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, rfc rfcVar) {
        wqb f73Var;
        wqb wqbVar;
        if (arrayList.isEmpty()) {
            rfcVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long N1 = ye7.t1(i).N1(longValue);
            if (N1 <= j && longValue > j) {
                N1 = fh3.j(ye7.t1(i).Q2(longValue));
            }
            hashMap.put(l, Long.valueOf(N1));
            j2 += N1;
            long j3 = j;
            e0b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (N1 > j3 ? 1 : (N1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && ye7.t1(i).Y3.getLong(um8.n(longValue, "ask_paid_message_", "_price"), j3) < N1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity u0 = hm.u0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.r0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        f73Var = S.getResourceProvider();
                        wqbVar = f73Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) hm.S2(nd6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', nd6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(u0, nd6.M0(2131748276, null), spannableStringBuilder, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mf(i, max, wqbVar, rfcVar, u0, arrayList, hashMap), wqbVar, true);
                        return true;
                    }
                } else {
                    wqbVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) hm.S2(nd6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', nd6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(u0, nd6.M0(2131748276, null), spannableStringBuilder2, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mf(i, max, wqbVar, rfcVar, u0, arrayList, hashMap), wqbVar, true);
                    return true;
                }
            }
            f73Var = new f73();
            wqbVar = f73Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) hm.S2(nd6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', nd6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(u0, nd6.M0(2131748276, null), spannableStringBuilder22, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mf(i, max, wqbVar, rfcVar, u0, arrayList, hashMap), wqbVar, true);
            return true;
        }
        rfcVar.a(hashMap);
        return false;
    }

    public static void a(y49 y49Var, int i, int i2, wqb wqbVar) {
        for (int i3 = 0; i3 < y49Var.getChildCount(); i3++) {
            View childAt = y49Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                asb.O((RadioButton) childAt, i, i2, wqbVar);
                return;
            }
        }
        y49Var.a(brb.v0(i, wqbVar), brb.v0(i2, wqbVar));
    }

    public static boolean a0(int i, long j) {
        long N1 = ye7.t1(i).N1(j);
        if (N1 <= 0 && j > 0) {
            N1 = fh3.j(ye7.t1(i).Q2(j));
        }
        if (N1 > 0 && N1 > ye7.t1(i).Y3.getLong(um8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
        int i;
        int i2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i3 = 1;
        int i4 = calendar.get(1);
        int i5 = calendar.get(2);
        int i6 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        int i8 = calendar.get(2);
        int i9 = calendar.get(5);
        ns7Var3.setMaxValue(i7);
        ns7Var3.setMinValue(i4);
        int value = ns7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        ns7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        ns7Var2.setMinValue(i2);
        int value2 = ns7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        ns7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        ns7Var.setMinValue(i3);
    }

    public static void b0(ik ikVar, ie ieVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            hm.t1(ikVar);
            String obj = ikVar.getText().toString();
            int i = brb.a;
            arb arbVar = new arb();
            File h = a.h();
            arbVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            arbVar.a = obj;
            brb.g0 = brb.Z0(brb.I.j0);
            arbVar.F = aec.t0;
            brb.v1(arbVar, true, true, false);
            op7.e().k(op7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), arbVar);
            ieVar.dismiss();
            SharedPreferences f1 = ye7.f1();
            if (f1.getBoolean("themehint", false)) {
                return;
            }
            f1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), nd6.M0(2131751643, null), 1).show();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public static long c(c61 c61Var, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3, ns7 ns7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((ns7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (ns7Var2.getValue() - 120) % 12);
        ns7Var.setMinValue(1);
        ns7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = ns7Var.getValue();
        int value3 = ns7Var3.getValue();
        int value4 = ns7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (c61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            c61Var.setText(nd6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.ie c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):ie");
    }

    public static void d(ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        ns7Var3.setMinValue(i3);
        int value = ns7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        ns7Var2.setMinValue(i);
        int value2 = ns7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        ns7Var.setMinValue(i2);
    }

    public static void d0(Context context, wqb wqbVar, String str, TLRPC.WebPage webPage, final rfc rfcVar, h72 h72Var) {
        final View view;
        Activity W = hm.W(context);
        if (W != null) {
            view = W.getCurrentFocus();
        } else {
            view = null;
        }
        final ie[] ieVarArr = new ie[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131746848, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131746849, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = brb.j5;
        asb.X(editTextBoldCursor, i, wqbVar);
        asb.D(editTextBoldCursor, brb.Oi, wqbVar);
        editTextBoldCursor.setHint(nd6.M0(2131746847, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(hm.L(16.0f), hm.L(13.0f), hm.L(16.0f), hm.L(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.A(brb.q6, wqbVar);
        if (str != null) {
            editTextBoldCursor.setText(str);
            editTextBoldCursor.setSelection(str.length());
        }
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                boolean matches;
                if (i2 != 6) {
                    return false;
                }
                nj njVar = nj.this;
                String trim = njVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = jk.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    hm.z3(njVar);
                    return true;
                }
                rfcVar.a(trim);
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    ieVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i, wqbVar)));
        wrb K = asb.K(0.06f, i);
        editTextBoldCursor.setBackground(b0);
        asb.j(editTextBoldCursor, b0, K, null, wqbVar);
        LinearLayout j = mk9.j(context, 1);
        j.addView((View) editTextBoldCursor, dve.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = g1d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            g1d g1dVar = new g1d(context, wqbVar);
            g1dVar.setWebPage(webPage);
            j.addView(g1dVar, dve.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        ieVar.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
        alertDialog$Builder.j(nd6.M0(2131751287, null), new o(editTextBoldCursor, rfcVar, (byte) 8));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new bh((byte) 7));
        if (h72Var != null) {
            alertDialog$Builder.h(nd6.M0(2131751531, null), new m0(h72Var, (byte) 16));
        }
        ieVarArr[0] = ieVar;
        ieVar.k0 = false;
        ieVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        ieVarArr[0].setOnShowListener(new ih(editTextBoldCursor, (byte) 0));
        ieVarArr[0].show();
        TextView textView = (TextView) ieVarArr[0].c(-3);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
        }
    }

    public static void e(TextView textView, ns7 ns7Var, lj ljVar, mj mjVar) {
        String str;
        String str2;
        int value = ns7Var.getValue();
        int value2 = ljVar.getValue();
        int value3 = mjVar.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
        int i = timeInMillis / 86400;
        int i2 = (timeInMillis % 86400) / 3600;
        int i3 = (timeInMillis % 3600) / 60;
        String str3 = "";
        if (i <= 0) {
            str = "";
        } else {
            str = nd6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = nd6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = nd6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(nd6.a0(null, null, 2131746869, nd6.a0(null, null, 2131746868, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = nd6.M0(2131689472, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            String str = tL_error.text;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -2120721660:
                    if (str.equals("CHANNELS_ADMIN_LOCATED_TOO_MUCH")) {
                        c = 0;
                        break;
                    }
                    break;
                case -2012133105:
                    if (str.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1763467626:
                    if (str.equals("USERS_TOO_FEW")) {
                        c = 2;
                        break;
                    }
                    break;
                case -538116776:
                    if (str.equals("USER_BLOCKED")) {
                        c = 3;
                        break;
                    }
                    break;
                case -512775857:
                    if (str.equals("USER_RESTRICTED")) {
                        c = 4;
                        break;
                    }
                    break;
                case -454039871:
                    if (str.equals("PEER_FLOOD")) {
                        c = 5;
                        break;
                    }
                    break;
                case -420079733:
                    if (str.equals("BOTS_TOO_MUCH")) {
                        c = 6;
                        break;
                    }
                    break;
                case 98635865:
                    if (str.equals("USER_KICKED")) {
                        c = 7;
                        break;
                    }
                    break;
                case 517420851:
                    if (str.equals("USER_BOT")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 845559454:
                    if (str.equals("YOU_BLOCKED_USER")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 916342611:
                    if (str.equals("USER_ADMIN_INVALID")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1047173446:
                    if (str.equals("CHAT_ADMIN_BAN_REQUIRED")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1167301807:
                    if (str.equals("USERS_TOO_MUCH")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 1227003815:
                    if (str.equals("USER_ID_INVALID")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 1253103379:
                    if (str.equals("ADMINS_TOO_MUCH")) {
                        c = 14;
                        break;
                    }
                    break;
                case 1355367367:
                    if (str.equals("CHANNELS_TOO_MUCH")) {
                        c = 15;
                        break;
                    }
                    break;
                case 1377621075:
                    if (str.equals("USER_CHANNELS_TOO_MUCH")) {
                        c = 16;
                        break;
                    }
                    break;
                case 1623167701:
                    if (str.equals("USER_NOT_MUTUAL_CONTACT")) {
                        c = 17;
                        break;
                    }
                    break;
                case 1754587486:
                    if (str.equals("CHAT_ADMIN_INVITE_REQUIRED")) {
                        c = 18;
                        break;
                    }
                    break;
                case 1916725894:
                    if (str.equals("USER_PRIVACY_RESTRICTED")) {
                        c = 19;
                        break;
                    }
                    break;
                case 1965565720:
                    if (str.equals("USER_ALREADY_PARTICIPANT")) {
                        c = 20;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    ieVar.U = nd6.M0(2131748480, null);
                    break;
                case 1:
                    ieVar.U = nd6.M0(2131746287, null);
                    break;
                case 2:
                    ieVar.U = nd6.M0(2131751681, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        ieVar.U = nd6.M0(2131752204, null);
                        break;
                    } else {
                        ieVar.U = nd6.M0(2131749111, null);
                        break;
                    }
                case 4:
                    ieVar.U = nd6.M0(2131743351, null);
                    break;
                case 5:
                    ieVar.U = nd6.M0(2131747825, null);
                    alertDialog$Builder.g(nd6.M0(2131748053, null), new h6(eVar, (byte) 2));
                    break;
                case 6:
                    if (z) {
                        ieVar.U = nd6.M0(2131752202, null);
                        break;
                    } else {
                        ieVar.U = nd6.M0(2131749109, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        ieVar.U = nd6.M0(2131754357, null);
                        break;
                    } else {
                        ieVar.U = nd6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    ieVar.U = nd6.M0(2131742441, null);
                    break;
                case '\n':
                    ieVar.U = nd6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        ieVar.U = nd6.M0(2131752205, null);
                        break;
                    } else {
                        ieVar.U = nd6.M0(2131749112, null);
                        break;
                    }
                case 14:
                    if (z) {
                        ieVar.U = nd6.M0(2131752203, null);
                        break;
                    } else {
                        ieVar.U = nd6.M0(2131749110, null);
                        break;
                    }
                case 15:
                    ieVar.S = nd6.M0(2131752216, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        ieVar.U = nd6.M0(2131752218, null);
                        break;
                    } else {
                        ieVar.U = nd6.M0(2131752217, null);
                        break;
                    }
                case 16:
                    ieVar.S = nd6.M0(2131752216, null);
                    ieVar.U = nd6.M0(2131743380, null);
                    break;
                case 17:
                    if (z) {
                        ieVar.U = nd6.M0(2131752201, null);
                        break;
                    } else {
                        ieVar.U = nd6.M0(2131749108, null);
                        break;
                    }
                case 18:
                    ieVar.U = nd6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        ieVar.U = nd6.M0(2131748833, null);
                        break;
                    } else if (z) {
                        ieVar.U = nd6.M0(2131748834, null);
                        break;
                    } else {
                        ieVar.U = nd6.M0(2131748831, null);
                        break;
                    }
                case 20:
                    ieVar.S = nd6.M0(2131742926, null);
                    ieVar.U = nd6.M0(2131742996, null);
                    break;
                default:
                    ieVar.U = nd6.M0(2131751038, null) + "\n" + tL_error.text;
                    break;
            }
            b10.u(null, 2131747526, alertDialog$Builder, null);
        }
    }

    public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
        TLRPC.User user;
        if (tL_messages_invitedUsers != null && !tL_messages_invitedUsers.missing_invitees.isEmpty() && chat != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
            int size = arrayList4.size();
            int i2 = 0;
            while (i2 < size) {
                TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                i2++;
                TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                if (tL_messages_invitedUsers.updates != null) {
                    for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                        user = tL_messages_invitedUsers.updates.users.get(i3);
                        if (user.id == tL_missingInvitee2.user_id) {
                            break;
                        }
                    }
                }
                user = null;
                if (user == null) {
                    user = ye7.t1(i).Y1(Long.valueOf(tL_missingInvitee2.user_id));
                }
                if (user != null) {
                    arrayList.add(user);
                    if (tL_missingInvitee2.premium_required_for_pm) {
                        arrayList2.add(Long.valueOf(user.id));
                    }
                    if (tL_missingInvitee2.premium_would_allow_invite) {
                        arrayList3.add(Long.valueOf(user.id));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                hm.d3(new o97(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static ie f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, rfc rfcVar, wqb wqbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int L;
        if (activity == null) {
            rfcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        ai2[] ai2VarArr = new ai2[1];
        boolean[] zArr = {false};
        xb xbVar = new xb(activity, (byte) 10);
        op7.i(xbVar);
        asb.X(xbVar, brb.j5, wqbVar);
        xbVar.setTextSize(1, 16.0f);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xbVar.setGravity(i | 48);
        xbVar.setText(charSequence);
        si siVar = new si(activity, ai2VarArr, (byte) 1);
        ie ieVar = alertDialog$Builder.a;
        ieVar.H = (byte) 6;
        alertDialog$Builder.n(siVar);
        TextView textView = new TextView(activity);
        te4.w(textView, brb.E8, wqbVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        siVar.addView(textView, dve.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        siVar.addView(xbVar, dve.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            ai2 ai2Var = new ai2(1, wqbVar, activity);
            ai2VarArr[0] = ai2Var;
            int i7 = brb.i6;
            hg0 f0 = brb.f0(brb.v0(i7, wqbVar), 7, hm.L(12.0f));
            wrb M = asb.M(i7);
            ai2Var.setBackground(f0);
            asb.j(ai2Var, f0, null, M, wqbVar);
            ai2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ai2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (nd6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            ai2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            ai2VarArr[0].e(charSequence2, "", false, false, false);
            ai2 ai2Var2 = ai2VarArr[0];
            if (nd6.a0) {
                i6 = hm.L(4.0f);
            } else {
                i6 = 0;
            }
            int L2 = hm.L(12.0f);
            if (nd6.a0) {
                L = 0;
            } else {
                L = hm.L(4.0f);
            }
            ai2Var2.setPadding(i6, L2, L, hm.L(12.0f));
            siVar.addView(ai2VarArr[0], dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            ai2VarArr[0].setOnClickListener(new df(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new ef((byte) 0, rfcVar, zArr));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        if (z) {
            ieVar.Y0 = true;
        }
        ieVar.show();
        return ieVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
        long j3;
        int i2;
        long j4;
        int i3;
        int i4;
        int i5;
        long j5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        String G;
        int i8;
        int i9;
        int i10;
        int value = ns7Var.getValue();
        int value2 = ns7Var2.getValue();
        int value3 = ns7Var3.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        int i11 = calendar.get(1);
        calendar.get(6);
        if (j2 > 0) {
            i2 = i11;
            calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            calendar.set(14, 0);
            j3 = currentTimeMillis;
            i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
            j4 = calendar.getTimeInMillis();
            i4 = 23;
            i5 = 59;
        } else {
            j3 = currentTimeMillis;
            i2 = i11;
            j4 = j2;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        int i12 = i5;
        if (j > 0) {
            j5 = TimeUnit.SECONDS.toMillis(j);
        } else {
            j5 = 60000;
        }
        long j6 = j5;
        long j7 = j3 + j6;
        calendar.setTimeInMillis(j7);
        int i13 = calendar.get(11);
        int i14 = calendar.get(12);
        long j8 = j4;
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        ns7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            ns7Var.setMaxValue(i3);
        }
        int value4 = ns7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        ns7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            ns7Var2.setMaxValue(i10);
        }
        int value5 = ns7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        ns7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            ns7Var3.setMaxValue(i9);
        }
        int value6 = ns7Var3.getValue();
        if (timeInMillis <= j7) {
            calendar.setTimeInMillis(j7);
        } else if (i15 > 0 && timeInMillis > j8) {
            calendar.setTimeInMillis(j8);
        }
        int i16 = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value4);
        calendar.set(11, value5);
        calendar.set(12, value6);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        if (textView != null) {
            if (value4 == 0) {
                i8 = 0;
            } else if (i2 == i16) {
                i8 = 1;
            } else {
                i8 = 2;
            }
            textView.setText(nd6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = nd6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = nd6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = nd6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = nd6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(nd6.a0("VoipChannelScheduleInfo", null, 2131743083, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(nd6.a0("VoipGroupScheduleInfo", null, 2131742962, objArr2));
            }
        } else {
            z = true;
            z2 = false;
        }
        if (timeInMillis - j3 > j6) {
            return z;
        }
        return z2;
    }

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.hh7 r37, defpackage.wqb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, hh7, wqb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat N0;
        if (fh3.y(j) && (N0 = ye7.t1(i).N0(Long.valueOf(-j))) != null && N0.slowmode_enabled && !de2.N(N0)) {
            if (!z) {
                TLRPC.ChatFull O0 = ye7.t1(i).O0(N0.id);
                if (O0 == null) {
                    O0 = nh7.a0(i).F0(N0.id, de2.T(N0), new CountDownLatch(1), false, false, 0);
                }
                if (O0 != null && O0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, N0.title, nd6.M0(2131744998, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(zv1 zv1Var, s67 s67Var, long j, wqb wqbVar, hn1 hn1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int L;
        int L2;
        if (zv1Var.getParentActivity() != null && s67Var != null) {
            k5 accountInstance = zv1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = ye7.t1(accountInstance.a).Y1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = ye7.t1(accountInstance.a).N0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, zv1Var.getParentActivity());
                ie ieVar = alertDialog$Builder.a;
                ieVar.Q0 = false;
                ieVar.O = new o1(hn1Var, (byte) 3);
                ieVar.S = nd6.M0(2131753653, null);
                if (user != null) {
                    ieVar.U = hm.S2(nd6.a0("BlockUserReplyAlert", null, 2131753647, nec.k(user, true)));
                } else {
                    ieVar.U = hm.S2(nd6.a0("BlockUserReplyAlert", null, 2131753647, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(zv1Var.getParentActivity());
                linearLayout.setOrientation(1);
                ai2[] ai2VarArr = {new ai2(1, wqbVar, zv1Var.getParentActivity())};
                ai2VarArr[0].setBackgroundDrawable(brb.L0(false));
                ai2VarArr[0].setTag(0);
                ai2VarArr[0].e(nd6.M0(2131751435, null), "", true, false, false);
                ai2 ai2Var = ai2VarArr[0];
                if (nd6.a0) {
                    L = hm.L(16.0f);
                } else {
                    L = hm.L(8.0f);
                }
                if (nd6.a0) {
                    L2 = hm.L(8.0f);
                } else {
                    L2 = hm.L(16.0f);
                }
                ai2Var.setPadding(L, 0, L2, 0);
                linearLayout.addView(ai2VarArr[0], dve.o(-1, -2));
                ai2VarArr[0].setOnClickListener(new kf(ai2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(nd6.M0(2131753656, null), new ki(user, accountInstance, zv1Var, chat, s67Var, ai2VarArr, wqbVar));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                zv1Var.showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
                }
            }
        }
    }

    public static ie i(Activity activity, fk fkVar) {
        if (aec.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        ie ieVar = alertDialog$Builder.a;
        ud udVar = ieVar.M0;
        ie[] ieVarArr = new ie[1];
        LinearLayout m = ht2.m(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (aec.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = aec.h(i).f();
                rc0 rc0Var = l5Var.e;
                rc0Var.q(f);
                l5Var.a.l(rw2.m(0, f.first_name, f.last_name), false);
                df0 df0Var = l5Var.c;
                df0Var.getImageReceiver().d = i;
                df0Var.g(f, rc0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                l5Var.setBackgroundDrawable(brb.L0(false));
                m.addView(l5Var, dve.o(-1, 50));
                l5Var.setOnClickListener(new c0(ieVarArr, udVar, fkVar, (byte) 4));
            }
        }
        ieVar.S = nd6.M0(2131745367, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(nd6.M0(2131752538, null), null);
        ieVarArr[0] = ieVar;
        return ieVar;
    }

    public static void i0(Context context, int i, long j) {
        my0 h = mk9.h(1, null, context, false);
        LinearLayout j2 = mk9.j(context, 1);
        j2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, dve.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232790);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, dve.e(-1, -1, 17));
        int L = hm.L(80.0f);
        int i2 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.w0(null, i2, false));
        wrb M = asb.M(i2);
        frameLayout2.setBackground(K);
        asb.j(frameLayout2, K, M, null, null);
        frameLayout.addView(frameLayout2, dve.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = brb.G6;
        te4.w(textView, i3, null, 1, 20.0f);
        textView.setText(nd6.M0(2131752573, null));
        textView.setGravity(17);
        TextView m = um8.m(j2, textView, dve.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        asb.X(m, i3, null);
        m.setTextSize(1, 14.0f);
        mk9.r(null, null, 2131752574, new Object[]{fh3.k(i, j)}, m);
        m.setGravity(17);
        j2.addView(m, dve.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        c61 c61Var = new c61(null, context, true);
        c61Var.i(nd6.M0(2131752575, null), false, true);
        j2.addView(c61Var, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.O = j2;
        c61Var.setOnClickListener(new ji(i, c61Var, h, j));
        h.J();
        h.show();
    }

    public static ie j(Context context, wqb wqbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131754204, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.U = M0;
        int i = brb.L5;
        alertDialog$Builder.l(2131624116, 72, brb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(nd6.M0(2131746995, null), new qh(context, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        return ieVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = nd6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = nd6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = nd6.M0(2131689472, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.a0("FloodWaitTime", null, 2131750614, G);
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            eVar.showDialog(ieVar, true, null);
        }
    }

    public static void k(Context context, wqb wqbVar, hk hkVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = brb.j5;
        if (wqbVar != null) {
            w0 = wqbVar.f(i);
            w02 = wqbVar.f(brb.h5);
            wqbVar.f(brb.Aj);
            wqbVar.f(brb.Ej);
            wqbVar.f(brb.E8);
            wqbVar.f(brb.G8);
            wqbVar.f(brb.i6);
            w03 = wqbVar.f(brb.Ji);
            w04 = wqbVar.f(brb.Fi);
            w05 = wqbVar.f(brb.Hi);
        } else {
            w0 = brb.w0(null, i, false);
            w02 = brb.w0(null, brb.h5, false);
            brb.w0(null, brb.Aj, false);
            brb.w0(null, brb.Ej, false);
            brb.w0(null, brb.E8, false);
            brb.w0(null, brb.G8, false);
            brb.w0(null, brb.i6, false);
            w03 = brb.w0(null, brb.Ji, false);
            w04 = brb.w0(null, brb.Fi, false);
            w05 = brb.w0(null, brb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        int i4 = w02;
        int i5 = w03;
        jcd jcdVar = new jcd(context, wqbVar);
        Object obj = jcdVar.b;
        ((my0) obj).w0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        qj qjVar = new qj(context, wqbVar, iArr);
        qjVar.setMinValue(0);
        qjVar.setMaxValue(16);
        qjVar.setTextColor(w0);
        qjVar.setValue(0);
        qjVar.setFormatter(new ph(iArr, (byte) 0));
        rj rjVar = new rj(context, qjVar, (byte) 0);
        rjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        rjVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131753838, null));
        textView.setTextColor(w0);
        ht2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        rjVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        sj sjVar = new sj(context, true, true, false, (byte) 0);
        linearLayout.addView(qjVar, dve.l(1.0f, 0, 270));
        sjVar.setPadding(0, 0, 0, 0);
        sjVar.setGravity(17);
        sjVar.setTextColor(i5);
        sjVar.setTextSize(hm.L(14.0f));
        sjVar.setTypeface(hm.o());
        int L = hm.L(8.0f);
        sjVar.setBackgroundDrawable(brb.i0(L, L, L, L, i2, i3, i3));
        rjVar.addView(sjVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
        sjVar.setText(nd6.M0(2131751367, null));
        qjVar.setOnValueChangedListener(new m0(sjVar, (byte) 17));
        sjVar.setOnClickListener(new ch(iArr, qjVar, hkVar, jcdVar, (byte) 1));
        my0 my0Var = (my0) obj;
        my0Var.O = rjVar;
        my0Var.show();
        my0Var.t0(i4);
        my0Var.K(i4);
    }

    public static void k0(Context context, wqb wqbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject c2 = ye7.t1(i).c2(j);
        LinearLayout j2 = mk9.j(context, 1);
        j2.addView(new swa(context, starGift, c2), dve.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        asb.X(textView, brb.j5, wqbVar);
        textView.setTextSize(1, 16.0f);
        mk9.r(null, null, 2131749333, new Object[]{fh3.G(null, null, c2)}, textView);
        j2.addView(textView, dve.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(nd6.M0(2131749334, null), new te(runnable, (byte) 1));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.o();
    }

    public static jcd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, rfc rfcVar, Runnable runnable, boolean z, boolean z2, wqb wqbVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        jcd jcdVar = new jcd(context, wqbVar);
        Object obj = jcdVar.b;
        ((my0) obj).w0 = false;
        ns7 ns7Var = new ns7(context, wqbVar);
        ns7Var.setTextOffset(hm.L(10.0f));
        ns7Var.setItemCount(5);
        ns7 ns7Var2 = new ns7(context, wqbVar);
        ns7Var2.setItemCount(5);
        ns7Var2.setTextOffset(-hm.L(10.0f));
        ns7 ns7Var3 = new ns7(context, wqbVar);
        ns7Var3.setItemCount(5);
        ns7Var3.setTextOffset(-hm.L(24.0f));
        ij ijVar = new ij(context, ns7Var, ns7Var2, ns7Var3);
        ijVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ijVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        te4.w(textView, brb.j5, wqbVar, 1, 20.0f);
        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ijVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        xe xeVar = new xe(ns7Var3, i7, ns7Var, ns7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(ns7Var, dve.l(0.25f, 0, 270));
        ns7Var.setMinValue(1);
        ns7Var.setMaxValue(31);
        ns7Var.setWrapSelectorWheel(false);
        ns7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(xeVar, (byte) 11);
        ns7Var.setOnScrollListener(m0Var);
        ns7Var2.setMinValue(0);
        ns7Var2.setMaxValue(11);
        ns7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(ns7Var2, dve.l(0.5f, 0, 270));
        ns7Var2.setFormatter(new e((byte) 17));
        ns7Var2.setOnScrollListener(m0Var);
        ns7Var3.setMinValue(i3);
        ns7Var3.setMaxValue(i7);
        ns7Var3.setWrapSelectorWheel(false);
        ns7Var3.setFormatter(new ye(i7, (byte) 0));
        linearLayout.addView(ns7Var3, dve.l(0.25f, 0, 270));
        ns7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            ns7Var.setValue(tL_birthday.day);
            ns7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                ns7Var3.setValue(tL_birthday.year);
            } else {
                ns7Var3.setValue(i7);
            }
        } else {
            ns7Var.setValue(calendar.get(5));
            ns7Var2.setValue(calendar.get(2));
            ns7Var3.setValue(i7);
        }
        xeVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            n86 n86Var = new n86(context, null);
            n86Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
            n86Var.setTextSize(1, 13.0f);
            asb.X(n86Var, brb.q5, wqbVar);
            asb.G(n86Var, brb.Xc, wqbVar);
            n86Var.setGravity(17);
            frameLayout2.addView(n86Var, dve.e(-2, -2, 17));
            ijVar.addView(frameLayout2, dve.o(-1, -2));
            int i8 = aec.t0;
            ze zeVar = new ze(i8, n86Var, (byte) 0);
            zeVar.run();
            op7.f(i8).h(frameLayout2, op7.k0, new zf2(zeVar, (byte) 3));
            rw2.r(i8).D(false);
        }
        if (z) {
            c61 c61Var = new c61(wqbVar, context, false);
            c61Var.i(nd6.M0(2131751603, null), false, true);
            c61Var.setOnClickListener(new af(ns7Var3, i7, xeVar, (byte) 0));
            ijVar.addView(c61Var, dve.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        textView2.setGravity(17);
        asb.X(textView2, brb.Ji, wqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        textView2.setText(str2);
        int L = hm.L(24.0f);
        int i9 = brb.Fi;
        int v0 = brb.v0(i9, wqbVar);
        int i10 = brb.Hi;
        int v02 = brb.v0(i10, wqbVar);
        hg0 i0 = brb.i0(L, L, L, L, v0, v02, v02);
        wrb M = asb.M(i9);
        wrb M2 = asb.M(i10);
        textView2.setBackground(i0);
        asb.j(textView2, i0, M, M2, wqbVar);
        s1f.b(textView2, 0.02f, 1.2f);
        if (z) {
            i = 0;
        } else {
            i = 15;
        }
        if (z2) {
            i2 = 0;
        } else {
            i2 = 16;
        }
        ijVar.addView(textView2, dve.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new bf(ns7Var, ns7Var2, ns7Var3, i7, jcdVar, rfcVar));
        if (z2) {
            c61 c61Var2 = new c61(wqbVar, context, false);
            c61Var2.i(nd6.M0(2131753676, null), false, true);
            c61Var2.f();
            c61Var2.setOnClickListener(new t(jcdVar, rfcVar, (byte) 12));
            ijVar.addView(c61Var2, dve.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((my0) obj).O = ijVar;
        return jcdVar;
    }

    public static void l0(Context context, wqb wqbVar, String str, boolean z, final kfc kfcVar) {
        int i;
        if (!hm.C1(context)) {
            return;
        }
        final ie[] ieVarArr = new ie[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131747474, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = brb.j5;
        asb.X(textView, i2, wqbVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(hm.L(14.0f), hm.L(12.0f), hm.L(14.0f), hm.L(12.0f));
        ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i2, wqbVar)));
        wrb K = asb.K(0.06f, i2);
        textView.setBackground(b0);
        asb.j(textView, b0, K, null, wqbVar);
        final ai2 ai2Var = new ai2(1, wqbVar, context);
        ai2Var.setMultiline(true);
        ai2Var.getTextView().getLayoutParams().width = -1;
        ai2Var.getTextView().setSingleLine(false);
        ai2Var.getTextView().setMaxLines(3);
        ai2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752826;
        } else {
            i = 2131752825;
        }
        ai2Var.e(nd6.M0(i, null), "", false, false, false);
        ai2Var.setOnClickListener(new qe(ai2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, dve.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(ai2Var, dve.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        ieVar.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
        alertDialog$Builder.j(nd6.M0(2131747512, null), new fe() {
            @Override
            public final void v(ie ieVar2, int i3) {
                byte b = r4;
                ie[] ieVarArr2 = ieVarArr;
                ai2 ai2Var2 = ai2Var;
                kfc kfcVar2 = kfcVar;
                switch (b) {
                    case 0:
                        kfcVar2.a(Boolean.TRUE, Boolean.valueOf(ai2Var2.b()));
                        ie ieVar3 = ieVarArr2[0];
                        if (ieVar3 != null) {
                            ieVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        kfcVar2.a(Boolean.FALSE, Boolean.valueOf(ai2Var2.b()));
                        ie ieVar4 = ieVarArr2[0];
                        if (ieVar4 != null) {
                            ieVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(nd6.M0(2131752538, null), new fe() {
            @Override
            public final void v(ie ieVar2, int i3) {
                byte b = r4;
                ie[] ieVarArr2 = ieVarArr;
                ai2 ai2Var2 = ai2Var;
                kfc kfcVar2 = kfcVar;
                switch (b) {
                    case 0:
                        kfcVar2.a(Boolean.TRUE, Boolean.valueOf(ai2Var2.b()));
                        ie ieVar3 = ieVarArr2[0];
                        if (ieVar3 != null) {
                            ieVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        kfcVar2.a(Boolean.FALSE, Boolean.valueOf(ai2Var2.b()));
                        ie ieVar4 = ieVarArr2[0];
                        if (ieVar4 != null) {
                            ieVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        ieVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, l11 l11Var, TLRPC.WebPage webPage, wqb wqbVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!hm.C1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!m11.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = m11.d(str, z);
            xf2 xf2Var = new xf2(context, str, j, z2, l11Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
            String M0 = nd6.M0(2131747474, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = brb.j5;
            asb.X(textView, i, wqbVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(hm.L(14.0f), hm.L(12.0f), hm.L(14.0f), hm.L(12.0f));
            ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i, wqbVar)));
            wrb K = asb.K(0.06f, i);
            textView.setBackground(b0);
            asb.j(textView, b0, K, null, wqbVar);
            LinearLayout j2 = mk9.j(context, 1);
            j2.addView(textView, dve.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = g1d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                g1d g1dVar = new g1d(context, wqbVar);
                g1dVar.setWebPage(webPage);
                j2.addView(g1dVar, dve.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            ieVar.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
            alertDialog$Builder.j(nd6.M0(2131747512, null), new m0(xf2Var, (byte) 18));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder.o();
            return;
        }
        Uri parse = Uri.parse(str);
        if (j == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$")) {
            z6 = true;
        } else {
            z6 = false;
        }
        m11.t(context, parse, z5, z2, z6, l11Var, null, false, true, false, false);
    }

    public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ?? r5;
        Context context = eVar.getContext();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        n86 n86Var = new n86(context, null);
        op7.i(n86Var);
        asb.X(n86Var, brb.j5, null);
        asb.G(n86Var, brb.Xc, null);
        n86Var.setTextSize(1, 16.0f);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n86Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        ie ieVar = alertDialog$Builder.a;
        ieVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.s(hm.L(18.0f));
        df0 df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(20.0f));
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(df0Var, dve.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        asb.W(yoaVar, brb.E8, null);
        yoaVar.setTextSize(20);
        yoaVar.setTypeface(hm.o());
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yoaVar.setGravity(i3 | 16);
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.l(user.first_name, false);
        if (user.scam) {
            yoaVar.i(brb.f1);
        } else if (user.fake) {
            yoaVar.i(brb.g1);
        } else if (user.verified) {
            Drawable e = b10.e(context, 2131232816);
            int i11 = brb.z9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.x(yoaVar, e, i11, null, mode);
            Drawable e2 = b10.e(context, 2131232817);
            asb.x(yoaVar, e2, brb.A9, null, mode);
            yoaVar.i(new go2(e, e2));
        }
        TextView textView = new TextView(context);
        asb.X(textView, brb.m5, null);
        um8.w(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new se(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(nd6.M0(2131748057, null).concat("  "));
        do2 do2Var = new do2(2131230876, 0);
        do2Var.n = 1;
        do2Var.c(hm.L(10.0f));
        valueOf.setSpan(do2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = nd6.a0;
        if (z) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i12 = i5 | 48;
        int i13 = 76;
        if (z) {
            i6 = 21;
        } else {
            i6 = 76;
        }
        float f = i6;
        if (z) {
            i7 = 76;
        } else {
            i7 = 21;
        }
        frameLayout.addView(yoaVar, dve.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = nd6.a0;
        if (z2) {
            i8 = 5;
        } else {
            i8 = 3;
        }
        int i14 = i8 | 48;
        if (z2) {
            i9 = 21;
        } else {
            i9 = 76;
        }
        float f2 = i9;
        if (!z2) {
            i13 = 21;
        }
        frameLayout.addView(textView, dve.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (nd6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(n86Var, dve.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (nec.B(user)) {
            rc0Var.p = 0.8f;
            rc0Var.f(12);
            r5 = 0;
            df0Var.n(null, null, rc0Var, user);
        } else {
            r5 = 0;
            rc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            rc0Var.q(user);
            df0Var.g(user, rc0Var);
        }
        alertDialog$Builder.j(nd6.M0(2131744540, r5), new te(runnable, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131752538, r5), r5);
        eVar.showDialog(ieVar, false, new ue(runnable2, (byte) 0));
        n86Var.setText(hm.N2(nd6.M0(2131752845, r5), -1, 0, new ve(ieVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static jcd o(Activity activity, hh7 hh7Var, wqb wqbVar) {
        if (activity == null) {
            return null;
        }
        jcd jcdVar = new jcd(activity, wqbVar);
        Object obj = jcdVar.b;
        ((my0) obj).w0 = false;
        ns7 ns7Var = new ns7(activity, wqbVar);
        ns7Var.setTextOffset(hm.L(10.0f));
        ns7Var.setItemCount(5);
        ns7 ns7Var2 = new ns7(activity, wqbVar);
        ns7Var2.setItemCount(5);
        ns7Var2.setTextOffset(-hm.L(10.0f));
        ns7 ns7Var3 = new ns7(activity, wqbVar);
        ns7Var3.setItemCount(5);
        ns7Var3.setTextOffset(-hm.L(24.0f));
        aj ajVar = new aj(activity, ns7Var, ns7Var2, ns7Var3, (byte) 6);
        ajVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ajVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(nd6.M0(2131752065, null));
        te4.w(textView, brb.j5, wqbVar, 1, 20.0f);
        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        xb xbVar = new xb(activity, (byte) 7);
        linearLayout.addView(ns7Var, dve.l(0.25f, 0, 270));
        ns7Var.setMinValue(1);
        ns7Var.setMaxValue(31);
        ns7Var.setWrapSelectorWheel(false);
        ns7Var.setFormatter(new bh((byte) 11));
        rg rgVar = new rg(ns7Var, ns7Var2, ns7Var3, (byte) 2);
        ns7Var.setOnValueChangedListener(rgVar);
        ns7Var2.setMinValue(0);
        ns7Var2.setMaxValue(11);
        ns7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(ns7Var2, dve.l(0.5f, 0, 270));
        ns7Var2.setFormatter(new bh((byte) 12));
        ns7Var2.setOnValueChangedListener(rgVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        ns7Var3.setMinValue(i);
        ns7Var3.setMaxValue(i2);
        ns7Var3.setWrapSelectorWheel(false);
        ns7Var3.setFormatter(new bh((byte) 13));
        linearLayout.addView(ns7Var3, dve.l(0.25f, 0, 270));
        ns7Var3.setOnValueChangedListener(rgVar);
        ns7Var.setValue(31);
        ns7Var2.setValue(12);
        ns7Var3.setValue(i2);
        b(ns7Var, ns7Var2, ns7Var3);
        xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        xbVar.setGravity(17);
        asb.X(xbVar, brb.Ji, wqbVar);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hm.o());
        xbVar.setText(nd6.M0(2131748787, null));
        int L = hm.L(8.0f);
        int i3 = brb.Fi;
        int v0 = brb.v0(i3, wqbVar);
        int i4 = brb.Hi;
        int v02 = brb.v0(i4, wqbVar);
        hg0 i0 = brb.i0(L, L, L, L, v0, v02, v02);
        wrb M = asb.M(i3);
        wrb M2 = asb.M(i4);
        xbVar.setBackground(i0);
        asb.j(xbVar, i0, M, M2, wqbVar);
        ajVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new xg(ns7Var, ns7Var2, ns7Var3, calendar, hh7Var, jcdVar, (byte) 2));
        ((my0) obj).O = ajVar;
        return jcdVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, l11 l11Var, TLRPC.WebPage webPage, wqb wqbVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof zv1) {
                j = ((zv1) eVar).x8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, l11Var, webPage, wqbVar);
        }
    }

    public static void p(e eVar, TLRPC.User user, boolean z) {
        String M0;
        String a0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (eVar.getParentActivity() != null && user != null && !nec.z(user) && aec.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = nd6.M0(2131743232, null);
                a0 = nd6.a0("VideoCallAlert", null, 2131743233, nec.r(user));
            } else {
                M0 = nd6.M0(2131752580, null);
                a0 = nd6.a0("CallAlert", null, 2131752581, nec.r(user));
            }
            TextView textView = new TextView(parentActivity);
            op7.i(textView);
            asb.X(textView, brb.j5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (nd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(hm.S2(a0));
            rc0 rc0Var = new rc0((wqb) null);
            rc0Var.s(hm.L(12.0f));
            rc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            rc0Var.q(user);
            df0 df0Var = new df0(parentActivity);
            df0Var.setRoundRadius(hm.L(20.0f));
            df0Var.g(user, rc0Var);
            if (nd6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(df0Var, dve.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            te4.w(textView2, brb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (nd6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = nd6.a0;
            if (z2) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i7 = i4 | 48;
            int i8 = 76;
            if (z2) {
                i5 = 21;
            } else {
                i5 = 76;
            }
            float f = i5;
            if (!z2) {
                i8 = 21;
            }
            frameLayout.addView(textView2, dve.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (nd6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, dve.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(nd6.M0(2131752583, null), new bi(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, wqb wqbVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = ye7.t1(i).g3;
        if ((i2 & 1) != 0) {
            b10.s(null, 2131748408, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            b10.s(null, 2131748410, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            b10.s(null, 2131748406, arrayList, 3, arrayList2);
        }
        arrayList.add(nd6.M0(2131748409, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        alertDialog$Builder.a.S = nd6.M0(2131748407, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            y49 y49Var = new y49(activity, wqbVar);
            y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            y49Var.setTag(Integer.valueOf(i3));
            a(y49Var, brb.g7, brb.E5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (rha.l0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            y49Var.b(charSequence, z2);
            int i4 = brb.i6;
            hg0 f0 = brb.f0(brb.w0(null, i4, false), 2, -1);
            wrb M = asb.M(i4);
            y49Var.setBackground(f0);
            asb.j(y49Var, f0, null, M, null);
            linearLayout.addView(y49Var);
            y49Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        }
        ie o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.fh7 r37, defpackage.wqb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, fh7, wqb):void");
    }

    public static void q0(int i, wqb wqbVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, eVar.getParentActivity());
            String M0 = nd6.M0(2131743539, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            if (i == 1) {
                ieVar.U = nd6.M0(2131751020, null);
            } else if (i == 2) {
                ieVar.U = nd6.M0(2131751032, null);
            } else if (i == 3) {
                ieVar.U = nd6.M0(2131751026, null);
            } else if (i == 4) {
                ieVar.U = nd6.M0(2131751019, null);
            } else if (i == 5) {
                ieVar.U = nd6.M0(2131751031, null);
            } else if (i == 6) {
                ieVar.U = nd6.M0(2131751025, null);
            } else if (i == 7) {
                ieVar.U = nd6.M0(2131751023, null);
            } else if (i == 8) {
                ieVar.U = nd6.M0(2131751024, null);
            } else if (i == 9) {
                ieVar.U = nd6.M0(2131751015, null);
            } else if (i == 10) {
                ieVar.U = nd6.M0(2131751027, null);
            } else if (i == 11) {
                ieVar.U = nd6.M0(2131751016, null);
            } else if (i == 12) {
                ieVar.U = nd6.M0(2131751028, null);
            } else if (i == 13) {
                ieVar.U = nd6.M0(2131751013, null);
            } else if (i == 14) {
                ieVar.U = nd6.M0(2131751014, null);
            } else if (i == 15) {
                ieVar.U = nd6.M0(2131751021, null);
            } else if (i == 16) {
                ieVar.U = nd6.M0(2131751022, null);
            } else if (i == 17) {
                ieVar.U = nd6.M0(2131751033, null);
            } else if (i == 18) {
                ieVar.U = nd6.M0(2131751034, null);
            } else if (i == 19) {
                ieVar.U = nd6.M0(2131751029, null);
            } else if (i == 20) {
                ieVar.U = nd6.M0(2131751030, null);
            } else if (i == 21) {
                ieVar.U = nd6.M0(2131751017, null);
            } else if (i == 22) {
                ieVar.U = nd6.M0(2131751018, null);
            }
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            eVar.showDialog(ieVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, fh7 fh7Var) {
        wqb wqbVar;
        if (eVar != null) {
            wqbVar = eVar.getResourceProvider();
        } else {
            wqbVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, fh7Var, wqbVar);
    }

    public static ie r0(e eVar, String str, String str2, wqb wqbVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            ie ieVar = L(eVar.getParentActivity(), str, str2, null, null, wqbVar).a;
            eVar.showDialog(ieVar);
            return ieVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.fh7 r53, final defpackage.wqb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, fh7, wqb):void");
    }

    public static ie s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        ie M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.c(-1)) != null) {
            asb.X(textView, brb.q7, null);
        }
        return M;
    }

    public static ie t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, wqb wqbVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = ye7.t1(aec.t0).X3;
        final String p = nr7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = ow6.g("color_", p, sharedPreferences, -16776961);
            } else if (fh3.y(j)) {
                i2 = sharedPreferences.getInt("GroupLed", -16776961);
            } else {
                i2 = sharedPreferences.getInt("MessagesLed", -16776961);
            }
        } else if (i == 1) {
            i2 = sharedPreferences.getInt("MessagesLed", -16776961);
        } else if (i == 0) {
            i2 = sharedPreferences.getInt("GroupLed", -16776961);
        } else if (i == 3) {
            i2 = sharedPreferences.getInt("StoriesLed", -16776961);
        } else if (i != 5 && i != 4) {
            i2 = sharedPreferences.getInt("ChannelLed", -16776961);
        } else {
            i2 = sharedPreferences.getInt("ReactionsLed", -16776961);
        }
        LinearLayout m = ht2.m(activity, 1);
        String[] strArr = {nd6.M0(2131751945, null), nd6.M0(2131751950, null), nd6.M0(2131751939, null), nd6.M0(2131751951, null), nd6.M0(2131751952, null), nd6.M0(2131751953, null), nd6.M0(2131751941, null), nd6.M0(2131751946, null), nd6.M0(2131751940, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            y49 y49Var = new y49(activity, wqbVar);
            y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            y49Var.setTag(Integer.valueOf(i4));
            int i5 = znb.e[i4];
            y49Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == znb.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            y49Var.b(str, z);
            m.addView(y49Var);
            y49Var.setOnClickListener(new ng(m, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        String M0 = nd6.M0(2131748711, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(nd6.M0(2131745246, null), new fe() {
            @Override
            public final void v(ie ieVar2, int i6) {
                SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(b10.i("color_", p), iArr2[0]);
                    nr7.n(aec.t0).f(j3, j2);
                } else {
                    int i8 = i;
                    if (i8 == 1) {
                        edit.putInt("MessagesLed", iArr2[0]);
                    } else if (i8 == 0) {
                        edit.putInt("GroupLed", iArr2[0]);
                    } else if (i8 == 3) {
                        edit.putInt("StoriesLed", iArr2[0]);
                    } else if (i8 != 5 && i8 != 4) {
                        edit.putInt("ChannelLed", iArr2[0]);
                    } else {
                        edit.putInt("ReactionLed", iArr2[0]);
                    }
                    nr7.n(aec.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(nd6.M0(2131748710, null), new lg(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(nd6.M0(2131751533, null), new o(p, runnable, (byte) 5));
        }
        return ieVar;
    }

    public static void t0(String str, e eVar) {
        Context context;
        if (str == null) {
            return;
        }
        if (eVar != null && eVar.getParentActivity() != null) {
            context = eVar.getParentActivity();
        } else {
            context = a.b;
        }
        Toast.makeText(context, str, 1).show();
    }

    public static void u(e eVar, String str, String str2, String str3) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = nd6.M0(2131751721, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.a0("ContactNotRegistered", null, 2131751722, rw2.m(0, str, str2));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131748896, null), new ag((byte) 0, str3, eVar));
        eVar.showDialog(ieVar);
    }

    public static ie u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = nd6.M0(2131689472, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = str;
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        if (z) {
            alertDialog$Builder.g(nd6.M0(2131743444, null), new qh(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final hh7 hh7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = brb.L5;
        alertDialog$Builder.l(2131624118, 72, brb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = hm.S2(nd6.M0(2131751707, null));
        alertDialog$Builder.j(nd6.M0(2131751706, null), new fe() {
            @Override
            public final void v(ie ieVar, int i2) {
                byte b = r2;
                hh7 hh7Var2 = hh7Var;
                switch (b) {
                    case 0:
                        hh7Var2.a(1);
                        return;
                    default:
                        hh7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(nd6.M0(2131751705, null), new fe() {
            @Override
            public final void v(ie ieVar, int i2) {
                byte b = r2;
                hh7 hh7Var2 = hh7Var;
                switch (b) {
                    case 0:
                        hh7Var2.a(1);
                        return;
                    default:
                        hh7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, ns7Var2.getValue());
        calendar.set(1, ns7Var3.getValue());
        ns7Var.setMinValue(1);
        ns7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, cg cgVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final ns7 ns7Var = new ns7(context, null);
        final ns7 ns7Var2 = new ns7(context, null);
        final ns7 ns7Var3 = new ns7(context, null);
        linearLayout.addView(ns7Var2, dve.l(0.3f, 0, -2));
        ns7Var2.setOnScrollListener(new ks7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                ns7 ns7Var4 = ns7Var3;
                ns7 ns7Var5 = ns7Var;
                ns7 ns7Var6 = ns7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            jk.d(ns7Var6, ns7Var5, ns7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            jk.d(ns7Var6, ns7Var5, ns7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            jk.d(ns7Var6, ns7Var5, ns7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        ns7Var.setMinValue(0);
        ns7Var.setMaxValue(11);
        linearLayout.addView(ns7Var, dve.l(0.3f, 0, -2));
        ns7Var.setFormatter(new e((byte) 22));
        ns7Var.setOnValueChangedListener(new rg(ns7Var2, ns7Var, ns7Var3, (byte) 0));
        ns7Var.setOnScrollListener(new ks7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                ns7 ns7Var4 = ns7Var3;
                ns7 ns7Var5 = ns7Var;
                ns7 ns7Var6 = ns7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            jk.d(ns7Var6, ns7Var5, ns7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            jk.d(ns7Var6, ns7Var5, ns7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            jk.d(ns7Var6, ns7Var5, ns7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        ns7Var3.setMinValue(i + i7);
        ns7Var3.setMaxValue(i2 + i7);
        ns7Var3.setValue(i7 + i3);
        linearLayout.addView(ns7Var3, dve.l(0.4f, 0, -2));
        ns7Var3.setOnValueChangedListener(new rg(ns7Var2, ns7Var, ns7Var3, (byte) 1));
        ns7Var3.setOnScrollListener(new ks7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                ns7 ns7Var4 = ns7Var3;
                ns7 ns7Var5 = ns7Var;
                ns7 ns7Var6 = ns7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            jk.d(ns7Var6, ns7Var5, ns7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            jk.d(ns7Var6, ns7Var5, ns7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            jk.d(ns7Var6, ns7Var5, ns7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(ns7Var2, ns7Var, ns7Var3);
        if (z) {
            d(ns7Var2, ns7Var, ns7Var3);
        }
        if (i4 != -1) {
            ns7Var2.setValue(i4);
            ns7Var.setValue(i5);
            ns7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(nd6.M0(2131745246, null), new sg(z, ns7Var2, ns7Var, ns7Var3, cgVar));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, hk hkVar) {
        Object obj;
        int i;
        if (context == null) {
            return;
        }
        int w0 = brb.w0(null, brb.j5, false);
        int w02 = brb.w0(null, brb.h5, false);
        brb.w0(null, brb.Aj, false);
        brb.w0(null, brb.Ej, false);
        brb.w0(null, brb.E8, false);
        brb.w0(null, brb.G8, false);
        brb.w0(null, brb.i6, false);
        int w03 = brb.w0(null, brb.Ji, false);
        int w04 = brb.w0(null, brb.Fi, false);
        int w05 = brb.w0(null, brb.Hi, false);
        jcd jcdVar = new jcd(context, (wqb) null);
        Object obj2 = jcdVar.b;
        ((my0) obj2).w0 = false;
        ns7 ns7Var = new ns7(context, null);
        ns7Var.setTextColor(w0);
        ns7Var.setTextOffset(hm.L(10.0f));
        ns7Var.setItemCount(5);
        ns7 ns7Var2 = new ns7(context, null);
        ns7Var2.setItemCount(5);
        ns7Var2.setTextColor(w0);
        ns7Var2.setTextOffset(-hm.L(10.0f));
        ns7 ns7Var3 = new ns7(context, null);
        ns7Var3.setItemCount(5);
        ns7Var3.setTextColor(w0);
        ns7Var3.setTextOffset(-hm.L(34.0f));
        aj ajVar = new aj(context, ns7Var, ns7Var2, ns7Var3, (byte) 2);
        ajVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ajVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        xb xbVar = new xb(context, (byte) 2);
        linearLayout.addView(ns7Var, dve.l(0.5f, 0, 270));
        ns7Var.setMinValue(0);
        ns7Var.setMaxValue(365);
        ns7Var.setWrapSelectorWheel(false);
        ns7Var.setFormatter(new e((byte) 25));
        jf jfVar = new jf(ns7Var, ns7Var2, ns7Var3, (byte) 1);
        ns7Var.setOnValueChangedListener(jfVar);
        ns7Var2.setMinValue(0);
        ns7Var2.setMaxValue(23);
        linearLayout.addView(ns7Var2, dve.l(0.2f, 0, 270));
        ns7Var2.setFormatter(new e((byte) 26));
        ns7Var2.setOnValueChangedListener(jfVar);
        ns7Var3.setMinValue(0);
        ns7Var3.setMaxValue(59);
        ns7Var3.setValue(0);
        ns7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(ns7Var3, dve.l(0.3f, 0, 270));
        ns7Var3.setOnValueChangedListener(jfVar);
        if (j > 0 && j != 2147483646) {
            long j2 = 1000 * j;
            obj = obj2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            i = w04;
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                ns7Var3.setValue(calendar.get(12));
                ns7Var2.setValue(calendar.get(11));
                ns7Var.setValue(timeInMillis);
            }
        } else {
            obj = obj2;
            i = w04;
        }
        g(null, null, 0L, 0L, 0, ns7Var, ns7Var2, ns7Var3);
        xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hm.o());
        int L = hm.L(8.0f);
        xbVar.setBackgroundDrawable(brb.i0(L, L, L, L, i, w05, w05));
        xbVar.setText(str2);
        ajVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new xg(ns7Var, ns7Var2, ns7Var3, calendar, hkVar, jcdVar, (byte) 0));
        my0 my0Var = (my0) obj;
        my0Var.O = ajVar;
        my0Var.show();
        my0Var.t0(w02);
        my0Var.K(w02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.s67 r51, final android.util.SparseArray[] r52, final defpackage.n67 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.hn1 r58, final defpackage.wqb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, s67, android.util.SparseArray[], n67, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, hn1, wqb):void");
    }

    public static ie z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = nd6.M0(2131748439, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131748440, null);
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131748442, null), new pe(launchActivity, (byte) 2));
        return ieVar;
    }
}
