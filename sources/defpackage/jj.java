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
public abstract class jj {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static id A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder T2 = hl.T2(xd6.M0(2131747023, null));
        id idVar = alertDialog$Builder.a;
        idVar.U = T2;
        int i = xrb.L5;
        alertDialog$Builder.l(2131624122, 72, xrb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(xd6.M0(2131747019, null), new oe(activity, (byte) 0));
        alertDialog$Builder.g(xd6.M0(2131751729, null), null);
        return idVar;
    }

    public static id B(Activity activity, boolean z, TLRPC.User user, oh7 oh7Var, trb trbVar) {
        int i;
        int i2;
        int w0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {xd6.M0(2131745337, null), xd6.M0(2131745336, null), xd6.M0(2131745335, null), xd6.M0(2131745334, null)};
        LinearLayout l = se4.l(activity, 1);
        l.setPadding(0, 0, 0, hl.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(xd6.M0(2131748590, null));
        } else if (user != null) {
            textView.setText(xd6.a0(null, null, 2131748587, jfc.k(user, true)));
        } else {
            textView.setText(xd6.M0(2131748588, null));
        }
        vsb.X(textView, xrb.j5, trbVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (xd6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        l.addView(textView, rwe.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            x59 x59Var = new x59(activity, trbVar);
            x59Var.d = (byte) 42;
            x59Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
            x59Var.setTag(Integer.valueOf(i5));
            a(x59Var, xrb.g7, xrb.E5, trbVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            x59Var.b(str, z2);
            l.addView(x59Var);
            x59Var.setOnClickListener(new nf(iArr, l));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        id idVar = alertDialog$Builder.a;
        if (z) {
            idVar.S = xd6.M0(2131748589, null);
        } else {
            int i6 = xrb.L5;
            if (trbVar != null) {
                w0 = trbVar.f(i6);
            } else {
                w0 = xrb.w0(null, i6, false);
            }
            idVar.c0 = new hia(activity, 0);
            idVar.d0 = w0;
            idVar.e0 = -1;
            if (trbVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(xd6.M0(2131745179, null), new o(iArr, oh7Var, (byte) 7));
        alertDialog$Builder.h(xd6.M0(2131752562, null), null);
        return idVar;
    }

    public static nx0 C(final long j, final long j2, final trb trbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        nx0 i = tn8.i(eVar.getParentActivity(), false, 1, trbVar);
        i.P = xd6.M0(2131747643, null);
        i.Q = true;
        CharSequence[] charSequenceArr = {xd6.a0("MuteFor", null, 2131748058, xd6.G(1, "Hours", new Object[0])), xd6.a0("MuteFor", null, 2131748058, xd6.G(8, "Hours", new Object[0])), xd6.a0("MuteFor", null, 2131748058, xd6.G(2, "Days", new Object[0])), xd6.M0(2131748059, null)};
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
                ls7.n(wec.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (e31.a(eVar2)) {
                    e31.z(eVar2, i3, 0, trbVar).j();
                }
            }
        };
        i.M = charSequenceArr;
        i.L = onClickListener;
        return i;
    }

    public static void D(Context context, trb trbVar, hj hjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = xrb.j5;
        if (trbVar != null) {
            w0 = trbVar.f(i);
            w02 = trbVar.f(xrb.h5);
            trbVar.f(xrb.Aj);
            trbVar.f(xrb.Ej);
            trbVar.f(xrb.E8);
            trbVar.f(xrb.G8);
            trbVar.f(xrb.i6);
            w03 = trbVar.f(xrb.Ji);
            w04 = trbVar.f(xrb.Fi);
            w05 = trbVar.f(xrb.Hi);
        } else {
            w0 = xrb.w0(null, i, false);
            w02 = xrb.w0(null, xrb.h5, false);
            xrb.w0(null, xrb.Aj, false);
            xrb.w0(null, xrb.Ej, false);
            xrb.w0(null, xrb.E8, false);
            xrb.w0(null, xrb.G8, false);
            xrb.w0(null, xrb.i6, false);
            w03 = xrb.w0(null, xrb.Ji, false);
            w04 = xrb.w0(null, xrb.Fi, false);
            w05 = xrb.w0(null, xrb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        pdd pddVar = new pdd(context, trbVar);
        Object obj = pddVar.b;
        ((nx0) obj).w0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        wi wiVar = new wi(context, trbVar, iArr);
        wiVar.setMinValue(0);
        wiVar.setMaxValue(20);
        wiVar.setTextColor(w0);
        wiVar.setValue(0);
        wiVar.setFormatter(new pg(iArr, (byte) 1));
        ri riVar = new ri(context, wiVar, (byte) 1);
        riVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        riVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131748056, null));
        textView.setTextColor(w0);
        ls2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        riVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        xb xbVar = new xb(context, (byte) 6);
        linearLayout.addView(wiVar, rwe.l(1.0f, 0, 270));
        wiVar.setOnValueChangedListener(new bg((byte) 18));
        xbVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hl.o());
        int M = hl.M(8.0f);
        xbVar.setBackgroundDrawable(xrb.i0(M, M, M, M, i2, i3, i3));
        xbVar.setText(xd6.M0(2131753851, null));
        riVar.addView(xbVar, rwe.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new cg(iArr, wiVar, hjVar, pddVar, (byte) 2));
        nx0 nx0Var = (nx0) obj;
        nx0Var.O = riVar;
        nx0Var.show();
        nx0Var.t0(w02);
        nx0Var.K(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        id idVar = alertDialog$Builder.a;
        idVar.S = str;
        HashMap hashMap = new HashMap();
        int i = xrb.L5;
        hashMap.put("info1", Integer.valueOf(xrb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(xrb.w0(null, i, false)));
        alertDialog$Builder.l(2131624110, 52, xrb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        idVar.X = true;
        alertDialog$Builder.j(xd6.M0(2131751998, null), null);
        idVar.U = str2;
        return alertDialog$Builder;
    }

    public static id F(Activity activity, long j, final long j2, int i, final Runnable runnable, trb trbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ef7.s1(wec.t0).X3;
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
            charSequenceArr = new String[]{xd6.M0(2131747599, null), xd6.M0(2131747601, null), xd6.M0(2131747600, null), xd6.M0(2131747602, null), xd6.M0(2131747598, null)};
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
                charSequenceArr2[0] = xd6.M0(2131747601, null);
                charSequenceArr2[1] = xd6.M0(2131747600, null);
                charSequenceArr2[c] = xd6.M0(2131747602, null);
                charSequenceArr2[3] = xd6.M0(2131747598, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = xd6.M0(2131747601, null);
            charSequenceArr22[1] = xd6.M0(2131747600, null);
            charSequenceArr22[c] = xd6.M0(2131747602, null);
            charSequenceArr22[3] = xd6.M0(2131747598, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = se4.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, trbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            x59 x59Var = new x59(activity, trbVar);
            x59Var.setPadding(hl.M(4.0f), i7, hl.M(4.0f), i7);
            x59Var.setTag(Integer.valueOf(i8));
            a(x59Var, xrb.g7, xrb.E5, trbVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            x59Var.b(charSequence, z);
            l.addView(x59Var);
            x59Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ef7.s1(wec.t0).X3.edit();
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
                        ls7.n(wec.t0).f(j4, j2);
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
                        ls7.n(wec.t0).g(i13);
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
        String M0 = xd6.M0(2131747625, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(xd6.M0(2131752562, null), null);
        return idVar;
    }

    public static void G(int i, long j, j63 j63Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ng ngVar = new ng(i, j, j63Var, context, photo);
            nx0 nx0Var = new nx0(1, (trb) j63Var, context, true);
            nx0Var.J();
            nx0Var.P = xd6.M0(2131745931, null);
            nx0Var.Q = true;
            og ogVar = new og(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, j63Var, ngVar, (byte) 0);
            nx0Var.M = new CharSequence[]{xd6.M0(2131745940, null), xd6.M0(2131745946, null), xd6.M0(2131745939, null), xd6.M0(2131745948, null), xd6.M0(2131745945, null), xd6.M0(2131745943, null), xd6.M0(2131745942, null), xd6.M0(2131745944, null)};
            nx0Var.N = new int[]{2131232103, 2131232343, 2131232346, 2131232076, 2131232342, 2131232345, 2131232347, 2131232344};
            nx0Var.L = ogVar;
            nx0Var.show();
        }
    }

    public static pdd H(final Context context, final long j, long j2, int i, boolean z, final hj hjVar, Runnable runnable, gj gjVar, trb trbVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        ai aiVar;
        ViewGroup viewGroup2;
        boolean[] zArr;
        r7 r7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        xb7 xb7Var;
        int[] iArr2;
        final di diVar;
        r7 r7Var2;
        int i2;
        View view;
        int i3;
        String[] strArr2;
        p59 p59Var;
        xb7 xb7Var2;
        ?? r4;
        int i4;
        final nx0 nx0Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = wec.h(wec.t0).e();
        final pdd pddVar = new pdd(context, trbVar);
        Object obj2 = pddVar.b;
        ((nx0) obj2).w0 = false;
        final kt7 kt7Var = new kt7(context, trbVar);
        int i5 = gjVar.a;
        int i6 = gjVar.c;
        int i7 = gjVar.b;
        kt7Var.setTextColor(i5);
        kt7Var.setTextOffset(hl.M(10.0f));
        kt7Var.setItemCount(5);
        final ?? kt7Var2 = new kt7(context, trbVar);
        kt7Var2.setWrapSelectorWheel(true);
        kt7Var2.setAllItemsCount(24);
        kt7Var2.setItemCount(5);
        kt7Var2.setTextColor(i5);
        kt7Var2.setTextOffset(-hl.M(10.0f));
        final ?? kt7Var3 = new kt7(context, trbVar);
        kt7Var3.setWrapSelectorWheel(true);
        kt7Var3.setAllItemsCount(60);
        kt7Var3.setItemCount(5);
        kt7Var3.setTextColor(i5);
        kt7Var3.setTextOffset(-hl.M(34.0f));
        ViewGroup frameLayout2 = new FrameLayout(context);
        ai aiVar2 = new ai(context, kt7Var, kt7Var2, kt7Var3, (byte) 1);
        aiVar2.setClipToPadding(false);
        aiVar2.setClipChildren(false);
        aiVar2.setOrientation(1);
        frameLayout2.addView(aiVar2, rwe.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        aiVar2.addView(frameLayout4, rwe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(xd6.M0(2131745234, null));
        } else {
            r22 = 0;
            textView.setText(xd6.M0(2131745579, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        frameLayout4.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!ig3.D(j) || j == e || (X1 = ef7.s1(wec.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            aiVar = aiVar2;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            r7Var = null;
        } else {
            String k = jfc.k(X1, true);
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
            aiVar = aiVar2;
            c = 2;
            zArr = zArr2;
            j3 = e;
            ViewGroup viewGroup3 = frameLayout4;
            r7Var = new r7(context, null, 0, gjVar.a, false, trbVar);
            context2 = context;
            r7Var.setLongClickEnabled(z2);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(2131231250);
            r7Var.setBackground(xrb.f0(i6, 1, -1));
            viewGroup3.addView(r7Var, rwe.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var.g(1, xd6.a0(null, null, 2131745570, str));
            r7Var.setContentDescription(xd6.M0(2131754834, null));
            viewGroup2 = viewGroup3;
        }
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, gjVar, (byte) 13));
            r7Var.setDelegate(new ie(hjVar, zArr, pddVar, (byte) 0));
        }
        ?? imageView = new ImageView(context2);
        p59 p59Var2 = new p59(2131624111, hl.M(24.0f), hl.M(24.0f), true, null);
        p59Var2.E(true);
        p59Var2.h = true;
        p59Var2.start();
        p59Var2.H(40);
        p59Var2.K(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(p59Var2);
        imageView.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(xrb.f0(i6, 1, -1));
        viewGroup2.addView(imageView, rwe.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        aiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final xb xbVar = new xb(context2, (byte) 1);
        linearLayout.addView(kt7Var, rwe.l(0.5f, 0, 270));
        kt7Var.setMinValue(0);
        kt7Var.setMaxValue(365);
        kt7Var.setWrapSelectorWheel(false);
        kt7Var.setFormatter(new e((byte) 18));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        it7 it7Var = new it7() {
            @Override
            public final void e(kt7 kt7Var4, int i8) {
                int i9;
                if (j4 == j) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                jj.g(xb.this, null, 0L, 0L, i9, kt7Var, kt7Var2, kt7Var3);
            }
        };
        kt7Var.setOnValueChangedListener(it7Var);
        kt7Var2.setMinValue(0);
        kt7Var2.setMaxValue(23);
        r7 r7Var3 = r7Var;
        linearLayout.addView(kt7Var2, rwe.l(0.2f, 0, 270));
        kt7Var2.setFormatter(new e((byte) 20));
        kt7Var2.setOnValueChangedListener(it7Var);
        kt7Var3.setMinValue(0);
        kt7Var3.setMaxValue(59);
        kt7Var3.setValue(0);
        kt7Var3.setFormatter(new e((byte) 21));
        linearLayout.addView(kt7Var3, rwe.l(0.3f, 0, 270));
        kt7Var3.setOnValueChangedListener(it7Var);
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
                kt7Var3.setValue(calendar.get(12));
                kt7Var2.setValue(calendar.get(11));
                kt7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(xbVar, null, 0L, 0L, j4 == j ? 1 : 0, kt7Var, kt7Var2, kt7Var3);
        if (ConnectionsManager.getInstance(wec.t0).isTestBackend()) {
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
            strArr[0] = xd6.M0(2131748246, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = xd6.M0(2131748248, null);
            strArr[4] = xd6.M0(2131748245, null);
            strArr[5] = xd6.M0(2131748249, null);
            strArr[6] = xd6.M0(2131748247, null);
            strArr[7] = xd6.M0(2131748251, null);
            strArr[8] = xd6.M0(2131748250, null);
            strArr[9] = xd6.M0(2131748244, null);
            xb7Var = null;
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
            xb7Var = null;
            strArr[0] = xd6.M0(2131748246, null);
            strArr[1] = xd6.M0(2131748248, null);
            strArr[c2] = xd6.M0(2131748245, null);
            strArr[3] = xd6.M0(2131748249, null);
            strArr[4] = xd6.M0(2131748247, null);
            strArr[5] = xd6.M0(2131748251, null);
            strArr[6] = xd6.M0(2131748250, null);
            strArr[7] = xd6.M0(2131748244, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            diVar = kt7Var2;
            r7Var2 = r7Var3;
            i2 = i7;
            view = imageView;
            i3 = 0;
            strArr2 = strArr3;
            p59Var = p59Var2;
            xb7Var2 = xb7Var;
            r4 = xb7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int v = xrb.v(i2, xrb.p1(0.075f, i5));
            int[] iArr4 = iArr;
            int p1 = xrb.p1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
            int M = hl.M(14.0f);
            int v2 = xrb.v(v, p1);
            textView2.setBackground(xrb.i0(M, M, M, M, v, v2, v2));
            textView2.setGravity(17);
            diVar = kt7Var2;
            i3 = 0;
            r7Var2 = r7Var3;
            view = imageView;
            p59Var = p59Var2;
            xb7Var2 = new xb7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            xb7Var2.run();
            frameLayout5.addView(textView2, rwe.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            aiVar.addView(frameLayout5, rwe.o(-1, -2));
            xb7Var = textView2;
            r4 = frameLayout5;
        }
        xbVar.setPadding(hl.M(34.0f), i3, hl.M(34.0f), i3);
        xbVar.setGravity(17);
        xbVar.setTextColor(gjVar.g);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hl.o());
        int i8 = gjVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        xbVar.setBackground(prb.e(i8, fArr));
        aiVar.addView(xbVar, rwe.t(-1, 48, 83, 16, 15, 16, 16));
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
                kt7 kt7Var4 = kt7Var;
                di diVar2 = diVar;
                ei eiVar = kt7Var3;
                boolean g = jj.g(null, null, 0L, 0L, i10, kt7Var4, diVar2, eiVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, kt7Var4.getValue());
                calendar4.set(11, diVar2.getValue());
                calendar4.set(12, eiVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z3 = zArr3[0];
                hjVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z3);
                ((nx0) pddVar.b).y0.run();
            }
        });
        nx0 nx0Var2 = (nx0) obj3;
        nx0Var2.O = viewGroup;
        nx0Var2.show();
        nx0Var2.setOnDismissListener(new wf(runnable, zArr4));
        nx0Var2.t0(i9);
        nx0Var2.K(i9);
        if (xb7Var != null) {
            i4 = 1;
            nx0Var = nx0Var2;
            xb7Var.setOnClickListener(new yg(frameLayout, trbVar, nx0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, xb7Var2));
        } else {
            i4 = 1;
            nx0Var = nx0Var2;
        }
        final ni5[] ni5VarArr = new ni5[i4];
        final r7 r7Var4 = r7Var2;
        final p59 p59Var3 = p59Var;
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
                p59 p59Var4 = p59Var3;
                int i15 = p59Var4.b0;
                if (!z3) {
                    if (i15 >= 40) {
                        p59Var4.H(0);
                    }
                    p59Var4.K(40);
                    p59Var4.start();
                } else {
                    if (i15 < 40) {
                        p59Var4.H(40);
                    }
                    p59Var4.K(80);
                    p59Var4.start();
                }
                ni5[] ni5VarArr2 = ni5VarArr;
                ni5 ni5Var = ni5VarArr2[0];
                if (ni5Var != null) {
                    ni5Var.f(true);
                    ni5VarArr2[0] = null;
                }
                ef7 s1 = ef7.s1(wec.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = ef7.s1(wec.t0).M0(Long.valueOf(-j6));
                ni5 ni5Var2 = new ni5(context, 3);
                ni5VarArr2[0] = ni5Var2;
                ni5Var2.s();
                ni5Var2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                ni5Var2.r(20.0f);
                ni5Var2.t(hl.M(12.0f), hl.M(4.0f), xrb.p1(0.25f, -16777216));
                if (gd2.V(M02)) {
                    if (zArr5[0]) {
                        i14 = 2131745574;
                    } else {
                        i14 = 2131745578;
                    }
                    M0 = xd6.M0(i14, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr5[0]) {
                            i12 = 2131745571;
                        } else {
                            i12 = 2131745575;
                        }
                        M0 = xd6.M0(i12, null);
                    } else {
                        if (zArr5[0]) {
                            i11 = 2131745573;
                        } else {
                            i11 = 2131745577;
                        }
                        M0 = xd6.a0(null, null, i11, jfc.l(X12));
                    }
                } else {
                    if (zArr5[0]) {
                        i10 = 2131745572;
                    } else {
                        i10 = 2131745576;
                    }
                    M0 = xd6.M0(i10, null);
                }
                ni5Var2.u(M0);
                ni5Var2.d = 5000L;
                if (r7Var4 != null) {
                    i13 = 42;
                } else {
                    i13 = -8;
                }
                ni5Var2.o(1.0f, -(i13 + 20));
                ni5Var2.r0 = new ug(ni5Var2, (byte) 0);
                nx0 nx0Var3 = nx0Var;
                nx0Var3.b.setClipToPadding(false);
                nx0Var3.b.setClipChildren(false);
                nx0Var3.b.addView(ni5Var2, rwe.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ni5Var2.w();
            }
        });
        return pddVar;
    }

    public static void I(Context context, long j, hj hjVar) {
        H(context, j, -1L, 0, false, hjVar, null, new gj(null), null);
    }

    public static void J(Context context, long j, hj hjVar, trb trbVar) {
        H(context, j, -1L, 0, false, hjVar, null, new gj(trbVar), trbVar);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, trb trbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        if (str == null) {
            str = xd6.M0(2131689472, null);
        }
        id idVar = alertDialog$Builder.a;
        idVar.S = str;
        idVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(str3, new td(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static id M(Context context, trb trbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        id idVar = alertDialog$Builder.a;
        idVar.S = str;
        idVar.U = charSequence;
        alertDialog$Builder.j(str2, new td(runnable, (byte) 4));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        return idVar;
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
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, trb trbVar, sh7 sh7Var) {
        View view;
        Activity X = hl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        id[] idVarArr = new id[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        id idVar = alertDialog$Builder.a;
        idVar.S = str;
        idVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = xrb.j5;
        vsb.X(editTextBoldCursor, i2, trbVar);
        vsb.D(editTextBoldCursor, xrb.Oi, trbVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(hl.M(16.0f), hl.M(11.0f), hl.M(16.0f), hl.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.A(xrb.q6, trbVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new af(editTextBoldCursor, i, sh7Var, idVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new gi(i, editTextBoldCursor));
        ShapeDrawable b0 = xrb.b0(hl.M(22.0f), xrb.p1(0.06f, xrb.v0(i2, trbVar)));
        rsb K = vsb.K(0.06f, i2);
        editTextBoldCursor.setBackground(b0);
        vsb.j(editTextBoldCursor, b0, K, null, trbVar);
        LinearLayout i3 = jl9.i(context, 1);
        i3.addView((View) editTextBoldCursor, rwe.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(i3);
        idVar.a = Math.min(hl.M(320.0f), (hl.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new bf((Object) editTextBoldCursor, i, sh7Var, (byte) 0));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new e((byte) 19));
        idVarArr[0] = idVar;
        if (eVar != null) {
            hl.V2(X, eVar.getClassGuid());
        }
        id idVar2 = idVarArr[0];
        idVar2.k0 = false;
        idVar2.setOnDismissListener(new cf(editTextBoldCursor, eVar, X, (byte) 0));
        idVarArr[0].setOnShowListener(new df(editTextBoldCursor, (byte) 0));
        idVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, trb trbVar, sh7 sh7Var) {
        O(context, eVar, xd6.M0(2131744448, null), xd6.M0(2131744455, null), xd6.M0(2131744429, null), null, 12, xd6.M0(2131751710, null), trbVar, sh7Var);
    }

    public static pdd Q(Context context, long j, final hj hjVar, trb trbVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int w0 = xrb.w0(null, xrb.j5, false);
        int w02 = xrb.w0(null, xrb.h5, false);
        xrb.w0(null, xrb.Aj, false);
        xrb.w0(null, xrb.Ej, false);
        xrb.w0(null, xrb.E8, false);
        xrb.w0(null, xrb.G8, false);
        int i7 = xrb.i6;
        xrb.w0(null, i7, false);
        int w03 = xrb.w0(null, xrb.Ji, false);
        int w04 = xrb.w0(null, xrb.Fi, false);
        xrb.w0(null, xrb.Hi, false);
        if (context == null) {
            return null;
        }
        final pdd pddVar = new pdd(context, trbVar);
        Object obj = pddVar.b;
        ((nx0) obj).w0 = false;
        final kt7 kt7Var = new kt7(context, trbVar);
        kt7Var.setTextColor(w0);
        kt7Var.setTextOffset(hl.M(10.0f));
        kt7Var.setItemCount(5);
        final ?? kt7Var2 = new kt7(context, trbVar);
        kt7Var2.setWrapSelectorWheel(true);
        kt7Var2.setAllItemsCount(24);
        kt7Var2.setItemCount(5);
        kt7Var2.setTextColor(w0);
        kt7Var2.setTextOffset(-hl.M(10.0f));
        final ?? kt7Var3 = new kt7(context, trbVar);
        kt7Var3.setWrapSelectorWheel(true);
        kt7Var3.setAllItemsCount(60);
        kt7Var3.setItemCount(5);
        kt7Var3.setTextColor(w0);
        kt7Var3.setTextOffset(-hl.M(34.0f));
        ai aiVar = new ai(context, kt7Var, kt7Var2, kt7Var3, (byte) 7);
        aiVar.setOrientation(1);
        LinearLayout i8 = jl9.i(context, 1);
        aiVar.addView(i8, rwe.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131744019;
        } else {
            i2 = 2131746814;
        }
        textView.setText(xd6.M0(i2, null));
        textView.setTextColor(w0);
        ls2.s(textView, 1, 20.0f);
        i8.addView(textView, rwe.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        vsb.X(textView2, xrb.z6, trbVar);
        ls2.q(14.0f, 1, 2131746813, textView2, null);
        i8.addView(textView2, rwe.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        aiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i9 = calendar.get(1);
        ys2 ys2Var = ef7.s1(wec.t0).l4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ys2Var.g(timeUnit) << 1;
        final long g2 = ef7.s1(wec.t0).l4.j.g(timeUnit) - 86400;
        final xb xbVar = new xb(context, (byte) 8);
        linearLayout.addView(kt7Var, rwe.l(0.5f, 0, 270));
        kt7Var.setMinValue(0);
        kt7Var.setMaxValue(365);
        kt7Var.setWrapSelectorWheel(false);
        kt7Var.setFormatter(new yd(i9, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        it7 it7Var = new it7() {
            @Override
            public final void e(kt7 kt7Var4, int i10) {
                jj.g(xb.this, null, g, g2, i3, kt7Var, kt7Var2, kt7Var3);
            }
        };
        kt7Var.setOnValueChangedListener(it7Var);
        kt7Var2.setMinValue(0);
        kt7Var2.setMaxValue(23);
        linearLayout.addView((View) kt7Var2, rwe.l(0.2f, 0, 270));
        kt7Var2.setFormatter(new e((byte) 23));
        kt7Var2.setOnValueChangedListener(it7Var);
        kt7Var3.setMinValue(0);
        kt7Var3.setMaxValue(59);
        kt7Var3.setValue(0);
        kt7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) kt7Var3, rwe.l(0.3f, 0, 270));
        kt7Var3.setOnValueChangedListener(it7Var);
        if (j > 0 && j != 2147483646) {
            long j2 = 1000 * j;
            i4 = w02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                kt7Var3.setValue(calendar.get(12));
                kt7Var2.setValue(calendar.get(11));
                kt7Var.setValue(timeInMillis);
            }
        } else {
            i4 = w02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(xbVar, null, g, g2, i3, kt7Var, kt7Var2, kt7Var3);
        xbVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hl.o());
        xbVar.setBackground(prb.e(w04, 8.0f));
        aiVar.addView(xbVar, rwe.t(-1, 48, 83, 16, 15, 16, 4));
        final int i10 = i3;
        xbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i10;
                kt7 kt7Var4 = kt7Var;
                bj bjVar = kt7Var2;
                cj cjVar = kt7Var3;
                boolean g3 = jj.g(null, null, j3, j4, b, kt7Var4, bjVar, cjVar);
                long epochMilli = LocalDate.now().plusDays(kt7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, bjVar.getValue());
                calendar2.set(12, cjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                hjVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((nx0) pddVar.b).y0.run();
            }
        });
        c3f.b(xbVar, 0.02f, 1.2f);
        xb xbVar2 = new xb(context, (byte) 9);
        xbVar2.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        xbVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748217;
        } else {
            i6 = 2131746811;
        }
        xbVar2.setText(xd6.M0(i6, null));
        xbVar2.setTextColor(w04);
        xbVar2.setTextSize(1, 14.0f);
        int M = hl.M(8.0f);
        int i11 = xrb.d6;
        int w05 = xrb.w0(null, i11, false);
        int w06 = xrb.w0(null, i5, false);
        hf0 i0 = xrb.i0(M, M, M, M, w05, w06, w06);
        rsb M2 = vsb.M(i11);
        rsb M3 = vsb.M(i5);
        xbVar2.setBackground(i0);
        vsb.j(xbVar2, i0, M2, M3, null);
        aiVar.addView(xbVar2, rwe.t(-1, 48, 83, 16, 0, 16, 16));
        xbVar2.setOnClickListener(new c0(zArr, hjVar, pddVar, (byte) 3));
        c3f.b(xbVar2, 0.02f, 1.2f);
        nx0 nx0Var = (nx0) obj;
        nx0Var.O = aiVar;
        nx0Var.show();
        nx0Var.setOnDismissListener(new h5(zArr));
        nx0Var.t0(i4);
        nx0Var.K(i4);
        return pddVar;
    }

    public static id R(e eVar, trb trbVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        v86 v86Var = new v86(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(xd6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new vi(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        v86Var.setText(spannableString);
        v86Var.setTextSize(1, 16.0f);
        vsb.G(v86Var, xrb.k5, trbVar);
        vsb.C(v86Var, xrb.l5, trbVar);
        v86Var.setPadding(hl.M(23.0f), 0, hl.M(23.0f), 0);
        v86Var.setMovementMethod(new dl((byte) 0));
        vsb.X(v86Var, xrb.j5, trbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, eVar.getParentActivity());
        alertDialog$Builder.n(v86Var);
        String M0 = xd6.M0(2131753971, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.j(xd6.M0(2131753969, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        return idVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, trb trbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        alertDialog$Builder.a.S = xd6.M0(2131748333, null);
        kt7 kt7Var = new kt7(context, null);
        kt7Var.setMinValue(0);
        kt7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            kt7Var.setValue(i);
        } else if (i == 30) {
            kt7Var.setValue(16);
        } else if (i == 60) {
            kt7Var.setValue(17);
        } else if (i == 3600) {
            kt7Var.setValue(18);
        } else if (i == 86400) {
            kt7Var.setValue(19);
        } else if (i == 604800) {
            kt7Var.setValue(20);
        } else if (i == 0) {
            kt7Var.setValue(0);
        }
        kt7Var.setFormatter(new bg((byte) 8));
        alertDialog$Builder.n(kt7Var);
        alertDialog$Builder.g(xd6.M0(2131751311, null), new o(encryptedChat, kt7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, wrb wrbVar, vrb vrbVar) {
        vrb vrbVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        vsb.F(editTextBoldCursor, xrb.u5, xrb.v5, xrb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = xd6.M0(2131748004, null);
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131751710, null), new bv9((byte) 27));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(hl.T2(xd6.M0(2131751071, null)));
        } else {
            textView.setText(xd6.M0(2131751072, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(hl.M(23.0f), hl.M(12.0f), hl.M(23.0f), hl.M(6.0f));
        int i3 = xrb.j5;
        vsb.X(textView, i3, null);
        linearLayout.addView(textView, rwe.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        vsb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.A(xrb.G6, null);
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, hl.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, rwe.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new mh((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        b00.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        b00.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        b00.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        b00.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        b00.r(16711680, hashMap, "Red", 16711807, "Rose");
        b00.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        b00.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        b00.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        b00.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        b00.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        b00.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        b00.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        b00.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        b00.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        b00.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        b00.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        b00.r(65280, hashMap, "Green", 43115, "Jade");
        b00.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        b00.r(776785, hashMap, "Malachite", 10026904, "Mint");
        b00.r(11394989, hashMap, "Moss", 3234721, "Azure");
        b00.r(255, hashMap, "Blue", 18347, "Cobalt");
        b00.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        b00.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        b00.r(128, hashMap, "Navy", 3101086, "Sapphire");
        b00.r(7788522, hashMap, "Sky", 32896, "Teal");
        b00.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        b00.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        b00.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        b00.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        b00.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        b00.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        b00.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        b00.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        b00.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        b00.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        b00.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        b00.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        b00.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        b00.r(15653316, hashMap, "Almond", 16776656, "Cream");
        b00.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        b00.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        b00.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        b00.r(16777215, hashMap, "White", 8421504, "Gray");
        b00.r(0, hashMap, "Black", 15266260, "Chrome");
        b00.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        b00.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        b00.r(2499381, hashMap, "Steel", 5220413, "Apple");
        b00.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        b00.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (vrbVar == null) {
            vrbVar2 = xrb.B0().i(false);
        } else {
            vrbVar2 = vrbVar;
        }
        if (vrbVar2 == null || (i2 = vrbVar2.c) == 0) {
            i2 = hl.q(xrb.r0())[0];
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
            str = uv6.p((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        df dfVar = new df(editTextBoldCursor, (byte) 2);
        id idVar = alertDialog$Builder.a;
        idVar.setOnShowListener(dfVar);
        eVar.showDialog(idVar);
        editTextBoldCursor.requestFocus();
        idVar.c(-1).setOnClickListener(new nh(eVar, editTextBoldCursor, vrbVar, wrbVar, idVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, ngc ngcVar) {
        if (activity == null) {
            return;
        }
        int w0 = xrb.w0(null, xrb.j5, false);
        int w02 = xrb.w0(null, xrb.h5, false);
        xrb.w0(null, xrb.Aj, false);
        xrb.w0(null, xrb.Ej, false);
        xrb.w0(null, xrb.E8, false);
        xrb.w0(null, xrb.G8, false);
        xrb.w0(null, xrb.i6, false);
        xrb.w0(null, xrb.Ji, false);
        xrb.w0(null, xrb.Fi, false);
        xrb.w0(null, xrb.Hi, false);
        nx0 i4 = tn8.i(activity, false, 1, null);
        i4.w0 = false;
        ?? kt7Var = new kt7(activity, null);
        ai aiVar = new ai(activity, kt7Var);
        aiVar.setOrientation(0);
        aiVar.setWeightSum(1.0f);
        kt7Var.setAllItemsCount(24);
        kt7Var.setItemCount(5);
        kt7Var.setTextColor(w0);
        kt7Var.setGravity(5);
        kt7Var.setTextOffset(-hl.M(12.0f));
        ?? kt7Var2 = new kt7(activity, null);
        kt7Var2.setWrapSelectorWheel(true);
        kt7Var2.setAllItemsCount(60);
        kt7Var2.setItemCount(5);
        kt7Var2.setTextColor(w0);
        kt7Var2.setGravity(3);
        kt7Var2.setTextOffset(hl.M(12.0f));
        final jg jgVar = new jg(i2, i3, (zh) kt7Var, (bi) kt7Var2, i, aiVar);
        aiVar.addView((View) kt7Var, rwe.l(0.5f, 0, 270));
        kt7Var.setFormatter(new bg((byte) 9));
        kt7Var.setOnValueChangedListener(new it7() {
            @Override
            public final void e(kt7 kt7Var3, int i5) {
                byte b = r2;
                jg jgVar2 = jgVar;
                switch (b) {
                    case 0:
                        jgVar2.a(Boolean.TRUE);
                        return;
                    default:
                        jgVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        aiVar.addView((View) kt7Var2, rwe.l(0.5f, 0, 270));
        kt7Var2.setFormatter(new bg((byte) 10));
        kt7Var2.setOnValueChangedListener(new it7() {
            @Override
            public final void e(kt7 kt7Var3, int i5) {
                byte b = r2;
                jg jgVar2 = jgVar;
                switch (b) {
                    case 0:
                        jgVar2.a(Boolean.TRUE);
                        return;
                    default:
                        jgVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        jgVar.a(Boolean.FALSE);
        ci ciVar = new ci(activity, kt7Var, kt7Var2);
        ciVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        frameLayout.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        ciVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
        ciVar.addView(aiVar, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        d51 d51Var = new d51(null, activity, true);
        d51Var.setRoundRadius(24);
        d51Var.i(xd6.M0(2131745392, null), false, true);
        d51Var.setOnClickListener(new g5(r1, (byte) 1));
        ciVar.addView(d51Var, rwe.t(-1, 48, 0, 16, 12, 16, 12));
        i4.O = ciVar;
        i4.show();
        i4.setOnDismissListener(new cf(ngcVar, kt7Var, kt7Var2, (byte) 1));
        i4.t0(w02);
        i4.K(w02);
        nx0[] nx0VarArr = {i4};
    }

    public static id V(Activity activity, final long j, final long j2, String str, final Runnable runnable, trb trbVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = ef7.s1(wec.t0).X3;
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
            strArr = new String[]{xd6.M0(2131743260, null), xd6.M0(2131745086, null), xd6.M0(2131748469, null), xd6.M0(2131743259, null)};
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
            strArr = new String[]{xd6.M0(2131743259, null), xd6.M0(2131743260, null), xd6.M0(2131745086, null), xd6.M0(2131748469, null), xd6.M0(2131747540, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = se4.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            x59 x59Var = new x59(activity, trbVar);
            x59Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
            x59Var.setTag(Integer.valueOf(i3));
            a(x59Var, xrb.g7, xrb.E5, trbVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            x59Var.b(str3, z);
            l.addView(x59Var);
            x59Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ef7.s1(wec.t0).X3.edit();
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
                        ls7.n(wec.t0).f(j3, j2);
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
                            ls7.n(wec.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            ls7.n(wec.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = wec.t0;
                            if (equals) {
                                ls7.n(i7).g(4);
                            } else {
                                ls7.n(i7).g(1);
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
        String M0 = xd6.M0(2131743261, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(xd6.M0(2131752562, null), null);
        return idVar;
    }

    public static id W(Context context, trb trbVar, String[] strArr, int i, String str, String str2, yt2 yt2Var) {
        trb trbVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    trbVar2 = trbVar;
                    z = true;
                    break;
                }
            }
        }
        trbVar2 = trbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, context);
        int i3 = xrb.L5;
        alertDialog$Builder.l(i, 72, xrb.w0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder T2 = hl.T2(str);
        id idVar = alertDialog$Builder.a;
        idVar.U = T2;
        if (z) {
            i2 = 2131747019;
        } else {
            i2 = 2131752882;
        }
        alertDialog$Builder.j(xd6.M0(i2, null), new ag(z, context, atomicBoolean, yt2Var, (byte) 0));
        alertDialog$Builder.g(xd6.M0(2131752877, null), new o(atomicBoolean, yt2Var, (byte) 6));
        idVar.setOnDismissListener(new gf(atomicBoolean, yt2Var, (byte) 1));
        return idVar;
    }

    public static void X(int i, long j, int i2, ngc ngcVar) {
        Y(i, j, i2, ngcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.ngc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj.Y(int, long, int, ngc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, ngc ngcVar) {
        trb j63Var;
        trb trbVar;
        if (arrayList.isEmpty()) {
            ngcVar.a(new HashMap());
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
            long M1 = ef7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = ig3.j(ef7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            e1b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && ef7.s1(i).Y3.getLong(tn8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = hl.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.r0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        j63Var = S.getResourceProvider();
                        trbVar = j63Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) hl.T2(xd6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) hl.T2(xd6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', xd6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, xd6.M0(2131748300, null), spannableStringBuilder, xd6.M0(2131748313, null), xd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new le(i, max, trbVar, ngcVar, v0, arrayList, hashMap), trbVar, true);
                        return true;
                    }
                } else {
                    trbVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) hl.T2(xd6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) hl.T2(xd6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', xd6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, xd6.M0(2131748300, null), spannableStringBuilder2, xd6.M0(2131748313, null), xd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new le(i, max, trbVar, ngcVar, v0, arrayList, hashMap), trbVar, true);
                    return true;
                }
            }
            j63Var = new j63();
            trbVar = j63Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) hl.T2(xd6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) hl.T2(xd6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', xd6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, xd6.M0(2131748300, null), spannableStringBuilder22, xd6.M0(2131748313, null), xd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new le(i, max, trbVar, ngcVar, v0, arrayList, hashMap), trbVar, true);
            return true;
        }
        ngcVar.a(hashMap);
        return false;
    }

    public static void a(x59 x59Var, int i, int i2, trb trbVar) {
        for (int i3 = 0; i3 < x59Var.getChildCount(); i3++) {
            View childAt = x59Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                vsb.O((RadioButton) childAt, i, i2, trbVar);
                return;
            }
        }
        x59Var.a(xrb.v0(i, trbVar), xrb.v0(i2, trbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = ef7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = ig3.j(ef7.s1(i).P2(j));
        }
        if (M1 > 0 && M1 > ef7.s1(i).Y3.getLong(tn8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3) {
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
        kt7Var3.setMaxValue(i7);
        kt7Var3.setMinValue(i4);
        int value = kt7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        kt7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        kt7Var2.setMinValue(i2);
        int value2 = kt7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        kt7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        kt7Var.setMinValue(i3);
    }

    public static void b0(ij ijVar, id idVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            hl.u1(ijVar);
            String obj = ijVar.getText().toString();
            int i = xrb.a;
            wrb wrbVar = new wrb();
            File h = a.h();
            wrbVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            wrbVar.a = obj;
            xrb.g0 = xrb.Z0(xrb.I.j0);
            wrbVar.F = wec.t0;
            xrb.v1(wrbVar, true, true, false);
            lq7.e().k(lq7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), wrbVar);
            idVar.dismiss();
            SharedPreferences e1 = ef7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), xd6.M0(2131751667, null), 1).show();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    public static long c(d51 d51Var, kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3, kt7 kt7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((kt7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (kt7Var2.getValue() - 120) % 12);
        kt7Var.setMinValue(1);
        kt7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = kt7Var.getValue();
        int value3 = kt7Var3.getValue();
        int value4 = kt7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (d51Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            d51Var.setText(xd6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.id c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):id");
    }

    public static void d(kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        kt7Var3.setMinValue(i3);
        int value = kt7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        kt7Var2.setMinValue(i);
        int value2 = kt7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        kt7Var.setMinValue(i2);
    }

    public static void d0(Context context, trb trbVar, String str, TLRPC.WebPage webPage, final ngc ngcVar, l62 l62Var) {
        final View view;
        Activity X = hl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final id[] idVarArr = new id[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131746872, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131746873, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = xrb.j5;
        vsb.X(editTextBoldCursor, i, trbVar);
        vsb.D(editTextBoldCursor, xrb.Oi, trbVar);
        editTextBoldCursor.setHint(xd6.M0(2131746871, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(hl.M(16.0f), hl.M(13.0f), hl.M(16.0f), hl.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.A(xrb.q6, trbVar);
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
                ni niVar = ni.this;
                String trim = niVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = jj.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    hl.A3(niVar);
                    return true;
                }
                ngcVar.a(trim);
                id idVar2 = idVarArr[0];
                if (idVar2 != null) {
                    idVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable b0 = xrb.b0(hl.M(22.0f), xrb.p1(0.06f, xrb.v0(i, trbVar)));
        rsb K = vsb.K(0.06f, i);
        editTextBoldCursor.setBackground(b0);
        vsb.j(editTextBoldCursor, b0, K, null, trbVar);
        LinearLayout i2 = jl9.i(context, 1);
        i2.addView((View) editTextBoldCursor, rwe.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i3 = n2d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            n2d n2dVar = new n2d(context, trbVar);
            n2dVar.setWebPage(webPage);
            i2.addView(n2dVar, rwe.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(i2);
        idVar.a = Math.min(hl.M(320.0f), (hl.q.x * 85) / 100);
        alertDialog$Builder.j(xd6.M0(2131751311, null), new o(editTextBoldCursor, ngcVar, (byte) 8));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new bg((byte) 7));
        if (l62Var != null) {
            alertDialog$Builder.h(xd6.M0(2131751555, null), new m0(l62Var, (byte) 14));
        }
        idVarArr[0] = idVar;
        idVar.k0 = false;
        idVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        idVarArr[0].setOnShowListener(new ig(editTextBoldCursor, (byte) 0));
        idVarArr[0].show();
        TextView textView = (TextView) idVarArr[0].c(-3);
        if (textView != null) {
            vsb.X(textView, xrb.q7, null);
        }
    }

    public static void e(TextView textView, kt7 kt7Var, li liVar, mi miVar) {
        String str;
        String str2;
        int value = kt7Var.getValue();
        int value2 = liVar.getValue();
        int value3 = miVar.getValue();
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
            str = xd6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = xd6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = xd6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(xd6.a0(null, null, 2131746893, xd6.a0(null, null, 2131746892, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = xd6.M0(2131689472, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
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
                    idVar.U = xd6.M0(2131748504, null);
                    break;
                case 1:
                    idVar.U = xd6.M0(2131746311, null);
                    break;
                case 2:
                    idVar.U = xd6.M0(2131751705, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        idVar.U = xd6.M0(2131752228, null);
                        break;
                    } else {
                        idVar.U = xd6.M0(2131749135, null);
                        break;
                    }
                case 4:
                    idVar.U = xd6.M0(2131743375, null);
                    break;
                case 5:
                    idVar.U = xd6.M0(2131747849, null);
                    alertDialog$Builder.g(xd6.M0(2131748077, null), new h6(eVar, (byte) 2));
                    break;
                case 6:
                    if (z) {
                        idVar.U = xd6.M0(2131752226, null);
                        break;
                    } else {
                        idVar.U = xd6.M0(2131749133, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        idVar.U = xd6.M0(2131754357, null);
                        break;
                    } else {
                        idVar.U = xd6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    idVar.U = xd6.M0(2131742392, null);
                    break;
                case '\n':
                    idVar.U = xd6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        idVar.U = xd6.M0(2131752229, null);
                        break;
                    } else {
                        idVar.U = xd6.M0(2131749136, null);
                        break;
                    }
                case 14:
                    if (z) {
                        idVar.U = xd6.M0(2131752227, null);
                        break;
                    } else {
                        idVar.U = xd6.M0(2131749134, null);
                        break;
                    }
                case 15:
                    idVar.S = xd6.M0(2131752240, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        idVar.U = xd6.M0(2131752242, null);
                        break;
                    } else {
                        idVar.U = xd6.M0(2131752241, null);
                        break;
                    }
                case 16:
                    idVar.S = xd6.M0(2131752240, null);
                    idVar.U = xd6.M0(2131743404, null);
                    break;
                case 17:
                    if (z) {
                        idVar.U = xd6.M0(2131752225, null);
                        break;
                    } else {
                        idVar.U = xd6.M0(2131749132, null);
                        break;
                    }
                case 18:
                    idVar.U = xd6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        idVar.U = xd6.M0(2131748857, null);
                        break;
                    } else if (z) {
                        idVar.U = xd6.M0(2131748858, null);
                        break;
                    } else {
                        idVar.U = xd6.M0(2131748855, null);
                        break;
                    }
                case 20:
                    idVar.S = xd6.M0(2131742950, null);
                    idVar.U = xd6.M0(2131743020, null);
                    break;
                default:
                    idVar.U = xd6.M0(2131751062, null) + "\n" + tL_error.text;
                    break;
            }
            b00.u(null, 2131747550, alertDialog$Builder, null);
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
                    user = ef7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                hl.e3(new u97(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static id f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, ngc ngcVar, trb trbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            ngcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        ch2[] ch2VarArr = new ch2[1];
        boolean[] zArr = {false};
        xb xbVar = new xb(activity, (byte) 10);
        lq7.i(xbVar);
        vsb.X(xbVar, xrb.j5, trbVar);
        xbVar.setTextSize(1, 16.0f);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xbVar.setGravity(i | 48);
        xbVar.setText(charSequence);
        sh shVar = new sh(activity, ch2VarArr, (byte) 1);
        id idVar = alertDialog$Builder.a;
        idVar.H = (byte) 6;
        alertDialog$Builder.n(shVar);
        TextView textView = new TextView(activity);
        se4.x(textView, xrb.E8, trbVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        shVar.addView(textView, rwe.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (xd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        shVar.addView(xbVar, rwe.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            ch2 ch2Var = new ch2(1, trbVar, activity);
            ch2VarArr[0] = ch2Var;
            int i7 = xrb.i6;
            hf0 f0 = xrb.f0(xrb.v0(i7, trbVar), 7, hl.M(12.0f));
            rsb M2 = vsb.M(i7);
            ch2Var.setBackground(f0);
            vsb.j(ch2Var, f0, null, M2, trbVar);
            ch2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ch2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (xd6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            ch2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            ch2VarArr[0].e(charSequence2, "", false, false, false);
            ch2 ch2Var2 = ch2VarArr[0];
            if (xd6.a0) {
                i6 = hl.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = hl.M(12.0f);
            if (xd6.a0) {
                M = 0;
            } else {
                M = hl.M(4.0f);
            }
            ch2Var2.setPadding(i6, M3, M, hl.M(12.0f));
            shVar.addView(ch2VarArr[0], rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            ch2VarArr[0].setOnClickListener(new de(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new ee((byte) 0, ngcVar, zArr));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        if (z) {
            idVar.Y0 = true;
        }
        idVar.show();
        return idVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3) {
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
        int value = kt7Var.getValue();
        int value2 = kt7Var2.getValue();
        int value3 = kt7Var3.getValue();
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
        kt7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            kt7Var.setMaxValue(i3);
        }
        int value4 = kt7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        kt7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            kt7Var2.setMaxValue(i10);
        }
        int value5 = kt7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        kt7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            kt7Var3.setMaxValue(i9);
        }
        int value6 = kt7Var3.getValue();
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
            textView.setText(xd6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = xd6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = xd6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = xd6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = xd6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(xd6.a0("VoipChannelScheduleInfo", null, 2131743107, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(xd6.a0("VoipGroupScheduleInfo", null, 2131742986, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.oh7 r37, defpackage.trb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, oh7, trb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (ig3.y(j) && (M0 = ef7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !gd2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = ef7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = uh7.a0(i).F0(M0.id, gd2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, xd6.M0(2131745022, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(cv1 cv1Var, a77 a77Var, long j, trb trbVar, jm1 jm1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (cv1Var.getParentActivity() != null && a77Var != null) {
            k5 accountInstance = cv1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = ef7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = ef7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, cv1Var.getParentActivity());
                id idVar = alertDialog$Builder.a;
                idVar.Q0 = false;
                idVar.O = new o1(jm1Var, (byte) 3);
                idVar.S = xd6.M0(2131753677, null);
                if (user != null) {
                    idVar.U = hl.T2(xd6.a0("BlockUserReplyAlert", null, 2131753671, jfc.k(user, true)));
                } else {
                    idVar.U = hl.T2(xd6.a0("BlockUserReplyAlert", null, 2131753671, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(cv1Var.getParentActivity());
                linearLayout.setOrientation(1);
                ch2[] ch2VarArr = {new ch2(1, trbVar, cv1Var.getParentActivity())};
                ch2VarArr[0].setBackgroundDrawable(xrb.L0(false));
                ch2VarArr[0].setTag(0);
                ch2VarArr[0].e(xd6.M0(2131751459, null), "", true, false, false);
                ch2 ch2Var = ch2VarArr[0];
                if (xd6.a0) {
                    M = hl.M(16.0f);
                } else {
                    M = hl.M(8.0f);
                }
                if (xd6.a0) {
                    M2 = hl.M(8.0f);
                } else {
                    M2 = hl.M(16.0f);
                }
                ch2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(ch2VarArr[0], rwe.o(-1, -2));
                ch2VarArr[0].setOnClickListener(new je(ch2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(xd6.M0(2131753680, null), new kh(user, accountInstance, cv1Var, chat, a77Var, ch2VarArr, trbVar));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                cv1Var.showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
                }
            }
        }
    }

    public static id i(Activity activity, fj fjVar) {
        if (wec.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        id idVar = alertDialog$Builder.a;
        uc ucVar = idVar.M0;
        id[] idVarArr = new id[1];
        LinearLayout l = se4.l(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (wec.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = wec.h(i).f();
                rb0 rb0Var = l5Var.e;
                rb0Var.q(f);
                l5Var.a.l(wv2.m(0, f.first_name, f.last_name), false);
                de0 de0Var = l5Var.c;
                de0Var.getImageReceiver().d = i;
                de0Var.g(f, rb0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
                l5Var.setBackgroundDrawable(xrb.L0(false));
                l.addView(l5Var, rwe.o(-1, 50));
                l5Var.setOnClickListener(new c0(idVarArr, ucVar, fjVar, (byte) 4));
            }
        }
        idVar.S = xd6.M0(2131745391, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(xd6.M0(2131752562, null), null);
        idVarArr[0] = idVar;
        return idVar;
    }

    public static void i0(Context context, int i, long j) {
        nx0 h = jl9.h(1, null, context, false);
        LinearLayout i2 = jl9.i(context, 1);
        i2.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i2.addView(frameLayout, rwe.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232792);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, rwe.e(-1, -1, 17));
        int M = hl.M(80.0f);
        int i3 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.w0(null, i3, false));
        rsb M2 = vsb.M(i3);
        frameLayout2.setBackground(K);
        vsb.j(frameLayout2, K, M2, null, null);
        frameLayout.addView(frameLayout2, rwe.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i4 = xrb.G6;
        se4.x(textView, i4, null, 1, 20.0f);
        textView.setText(xd6.M0(2131752597, null));
        textView.setGravity(17);
        TextView m = tn8.m(i2, textView, rwe.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        vsb.X(m, i4, null);
        m.setTextSize(1, 14.0f);
        jl9.q(null, null, 2131752598, new Object[]{ig3.k(i, j)}, m);
        m.setGravity(17);
        i2.addView(m, rwe.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        d51 d51Var = new d51(null, context, true);
        d51Var.i(xd6.M0(2131752599, null), false, true);
        i2.addView(d51Var, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.O = i2;
        d51Var.setOnClickListener(new jh(i, d51Var, h, j));
        h.J();
        h.show();
    }

    public static id j(Context context, trb trbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131754228, null);
        id idVar = alertDialog$Builder.a;
        idVar.U = M0;
        int i = xrb.L5;
        alertDialog$Builder.l(2131624118, 72, xrb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(xd6.M0(2131747019, null), new qg(context, (byte) 0));
        alertDialog$Builder.g(xd6.M0(2131751729, null), null);
        return idVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = xd6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = xd6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = xd6.M0(2131689472, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.a0("FloodWaitTime", null, 2131750638, G);
            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
            eVar.showDialog(idVar, true, null);
        }
    }

    public static void k(Context context, trb trbVar, hj hjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = xrb.j5;
        if (trbVar != null) {
            w0 = trbVar.f(i);
            w02 = trbVar.f(xrb.h5);
            trbVar.f(xrb.Aj);
            trbVar.f(xrb.Ej);
            trbVar.f(xrb.E8);
            trbVar.f(xrb.G8);
            trbVar.f(xrb.i6);
            w03 = trbVar.f(xrb.Ji);
            w04 = trbVar.f(xrb.Fi);
            w05 = trbVar.f(xrb.Hi);
        } else {
            w0 = xrb.w0(null, i, false);
            w02 = xrb.w0(null, xrb.h5, false);
            xrb.w0(null, xrb.Aj, false);
            xrb.w0(null, xrb.Ej, false);
            xrb.w0(null, xrb.E8, false);
            xrb.w0(null, xrb.G8, false);
            xrb.w0(null, xrb.i6, false);
            w03 = xrb.w0(null, xrb.Ji, false);
            w04 = xrb.w0(null, xrb.Fi, false);
            w05 = xrb.w0(null, xrb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        int i4 = w02;
        int i5 = w03;
        pdd pddVar = new pdd(context, trbVar);
        Object obj = pddVar.b;
        ((nx0) obj).w0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        qi qiVar = new qi(context, trbVar, iArr);
        qiVar.setMinValue(0);
        qiVar.setMaxValue(16);
        qiVar.setTextColor(w0);
        qiVar.setValue(0);
        qiVar.setFormatter(new pg(iArr, (byte) 0));
        ri riVar = new ri(context, qiVar, (byte) 0);
        riVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        riVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131753862, null));
        textView.setTextColor(w0);
        ls2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        riVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        si siVar = new si(context, true, true, false, (byte) 0);
        linearLayout.addView(qiVar, rwe.l(1.0f, 0, 270));
        siVar.setPadding(0, 0, 0, 0);
        siVar.setGravity(17);
        siVar.setTextColor(i5);
        siVar.setTextSize(hl.M(14.0f));
        siVar.setTypeface(hl.o());
        int M = hl.M(8.0f);
        siVar.setBackgroundDrawable(xrb.i0(M, M, M, M, i2, i3, i3));
        riVar.addView(siVar, rwe.t(-1, 48, 83, 16, 15, 16, 16));
        siVar.setText(xd6.M0(2131751391, null));
        qiVar.setOnValueChangedListener(new m0(siVar, (byte) 15));
        siVar.setOnClickListener(new cg(iArr, qiVar, hjVar, pddVar, (byte) 1));
        nx0 nx0Var = (nx0) obj;
        nx0Var.O = riVar;
        nx0Var.show();
        nx0Var.t0(i4);
        nx0Var.K(i4);
    }

    public static void k0(Context context, trb trbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = ef7.s1(i).b2(j);
        LinearLayout i2 = jl9.i(context, 1);
        i2.addView(new sxa(context, starGift, b2), rwe.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        vsb.X(textView, xrb.j5, trbVar);
        textView.setTextSize(1, 16.0f);
        jl9.q(null, null, 2131749357, new Object[]{ig3.G(null, null, b2)}, textView);
        i2.addView(textView, rwe.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(xd6.M0(2131749358, null), new td(runnable, (byte) 1));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public static pdd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, ngc ngcVar, Runnable runnable, boolean z, boolean z2, trb trbVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        pdd pddVar = new pdd(context, trbVar);
        Object obj = pddVar.b;
        ((nx0) obj).w0 = false;
        kt7 kt7Var = new kt7(context, trbVar);
        kt7Var.setTextOffset(hl.M(10.0f));
        kt7Var.setItemCount(5);
        kt7 kt7Var2 = new kt7(context, trbVar);
        kt7Var2.setItemCount(5);
        kt7Var2.setTextOffset(-hl.M(10.0f));
        kt7 kt7Var3 = new kt7(context, trbVar);
        kt7Var3.setItemCount(5);
        kt7Var3.setTextOffset(-hl.M(24.0f));
        ii iiVar = new ii(context, kt7Var, kt7Var2, kt7Var3);
        iiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        iiVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        se4.x(textView, xrb.j5, trbVar, 1, 20.0f);
        frameLayout.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        iiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        xd xdVar = new xd(kt7Var3, i7, kt7Var, kt7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(kt7Var, rwe.l(0.25f, 0, 270));
        kt7Var.setMinValue(1);
        kt7Var.setMaxValue(31);
        kt7Var.setWrapSelectorWheel(false);
        kt7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(xdVar, (byte) 9);
        kt7Var.setOnScrollListener(m0Var);
        kt7Var2.setMinValue(0);
        kt7Var2.setMaxValue(11);
        kt7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(kt7Var2, rwe.l(0.5f, 0, 270));
        kt7Var2.setFormatter(new e((byte) 17));
        kt7Var2.setOnScrollListener(m0Var);
        kt7Var3.setMinValue(i3);
        kt7Var3.setMaxValue(i7);
        kt7Var3.setWrapSelectorWheel(false);
        kt7Var3.setFormatter(new yd(i7, (byte) 0));
        linearLayout.addView(kt7Var3, rwe.l(0.25f, 0, 270));
        kt7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            kt7Var.setValue(tL_birthday.day);
            kt7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                kt7Var3.setValue(tL_birthday.year);
            } else {
                kt7Var3.setValue(i7);
            }
        } else {
            kt7Var.setValue(calendar.get(5));
            kt7Var2.setValue(calendar.get(2));
            kt7Var3.setValue(i7);
        }
        xdVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            v86 v86Var = new v86(context, null);
            v86Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
            v86Var.setTextSize(1, 13.0f);
            vsb.X(v86Var, xrb.q5, trbVar);
            vsb.G(v86Var, xrb.Xc, trbVar);
            v86Var.setGravity(17);
            frameLayout2.addView(v86Var, rwe.e(-2, -2, 17));
            iiVar.addView(frameLayout2, rwe.o(-1, -2));
            int i8 = wec.t0;
            zd zdVar = new zd(i8, v86Var, (byte) 0);
            zdVar.run();
            lq7.f(i8).h(frameLayout2, lq7.k0, new df2(zdVar, (byte) 3));
            wv2.r(i8).D(false);
        }
        if (z) {
            d51 d51Var = new d51(trbVar, context, false);
            d51Var.i(xd6.M0(2131751627, null), false, true);
            d51Var.setOnClickListener(new ae(kt7Var3, i7, xdVar, (byte) 0));
            iiVar.addView(d51Var, rwe.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        textView2.setGravity(17);
        vsb.X(textView2, xrb.Ji, trbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setText(str2);
        int M = hl.M(24.0f);
        int i9 = xrb.Fi;
        int v0 = xrb.v0(i9, trbVar);
        int i10 = xrb.Hi;
        int v02 = xrb.v0(i10, trbVar);
        hf0 i0 = xrb.i0(M, M, M, M, v0, v02, v02);
        rsb M2 = vsb.M(i9);
        rsb M3 = vsb.M(i10);
        textView2.setBackground(i0);
        vsb.j(textView2, i0, M2, M3, trbVar);
        c3f.b(textView2, 0.02f, 1.2f);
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
        iiVar.addView(textView2, rwe.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new be(kt7Var, kt7Var2, kt7Var3, i7, pddVar, ngcVar));
        if (z2) {
            d51 d51Var2 = new d51(trbVar, context, false);
            d51Var2.i(xd6.M0(2131753700, null), false, true);
            d51Var2.f();
            d51Var2.setOnClickListener(new t(pddVar, ngcVar, (byte) 12));
            iiVar.addView(d51Var2, rwe.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((nx0) obj).O = iiVar;
        return pddVar;
    }

    public static void l0(Context context, trb trbVar, String str, boolean z, final ggc ggcVar) {
        int i;
        if (!hl.D1(context)) {
            return;
        }
        final id[] idVarArr = new id[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131747498, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = xrb.j5;
        vsb.X(textView, i2, trbVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(hl.M(14.0f), hl.M(12.0f), hl.M(14.0f), hl.M(12.0f));
        ShapeDrawable b0 = xrb.b0(hl.M(22.0f), xrb.p1(0.06f, xrb.v0(i2, trbVar)));
        rsb K = vsb.K(0.06f, i2);
        textView.setBackground(b0);
        vsb.j(textView, b0, K, null, trbVar);
        final ch2 ch2Var = new ch2(1, trbVar, context);
        ch2Var.setMultiline(true);
        ch2Var.getTextView().getLayoutParams().width = -1;
        ch2Var.getTextView().setSingleLine(false);
        ch2Var.getTextView().setMaxLines(3);
        ch2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752850;
        } else {
            i = 2131752849;
        }
        ch2Var.e(xd6.M0(i, null), "", false, false, false);
        ch2Var.setOnClickListener(new qd(ch2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, rwe.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(ch2Var, rwe.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        idVar.a = Math.min(hl.M(320.0f), (hl.q.x * 85) / 100);
        alertDialog$Builder.j(xd6.M0(2131747536, null), new fd() {
            @Override
            public final void u(id idVar2, int i3) {
                byte b = r4;
                id[] idVarArr2 = idVarArr;
                ch2 ch2Var2 = ch2Var;
                ggc ggcVar2 = ggcVar;
                switch (b) {
                    case 0:
                        ggcVar2.a(Boolean.TRUE, Boolean.valueOf(ch2Var2.b()));
                        id idVar3 = idVarArr2[0];
                        if (idVar3 != null) {
                            idVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        ggcVar2.a(Boolean.FALSE, Boolean.valueOf(ch2Var2.b()));
                        id idVar4 = idVarArr2[0];
                        if (idVar4 != null) {
                            idVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(xd6.M0(2131752562, null), new fd() {
            @Override
            public final void u(id idVar2, int i3) {
                byte b = r4;
                id[] idVarArr2 = idVarArr;
                ch2 ch2Var2 = ch2Var;
                ggc ggcVar2 = ggcVar;
                switch (b) {
                    case 0:
                        ggcVar2.a(Boolean.TRUE, Boolean.valueOf(ch2Var2.b()));
                        id idVar3 = idVarArr2[0];
                        if (idVar3 != null) {
                            idVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        ggcVar2.a(Boolean.FALSE, Boolean.valueOf(ch2Var2.b()));
                        id idVar4 = idVarArr2[0];
                        if (idVar4 != null) {
                            idVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        idVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, m01 m01Var, TLRPC.WebPage webPage, trb trbVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!hl.D1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!n01.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = n01.d(str, z);
            bf2 bf2Var = new bf2(context, str, j, z2, m01Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
            String M0 = xd6.M0(2131747498, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = xrb.j5;
            vsb.X(textView, i, trbVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(hl.M(14.0f), hl.M(12.0f), hl.M(14.0f), hl.M(12.0f));
            ShapeDrawable b0 = xrb.b0(hl.M(22.0f), xrb.p1(0.06f, xrb.v0(i, trbVar)));
            rsb K = vsb.K(0.06f, i);
            textView.setBackground(b0);
            vsb.j(textView, b0, K, null, trbVar);
            LinearLayout i2 = jl9.i(context, 1);
            i2.addView(textView, rwe.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i3 = n2d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                n2d n2dVar = new n2d(context, trbVar);
                n2dVar.setWebPage(webPage);
                i2.addView(n2dVar, rwe.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(i2);
            idVar.a = Math.min(hl.M(320.0f), (hl.q.x * 85) / 100);
            alertDialog$Builder.j(xd6.M0(2131747536, null), new m0(bf2Var, (byte) 16));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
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
        n01.t(context, parse, z5, z2, z6, m01Var, null, false, true, false, false);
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
        v86 v86Var = new v86(context, null);
        lq7.i(v86Var);
        vsb.X(v86Var, xrb.j5, null);
        vsb.G(v86Var, xrb.Xc, null);
        v86Var.setTextSize(1, 16.0f);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        v86Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        id idVar = alertDialog$Builder.a;
        idVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.s(hl.M(18.0f));
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(hl.M(20.0f));
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(de0Var, rwe.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        vsb.W(xpaVar, xrb.E8, null);
        xpaVar.setTextSize(20);
        xpaVar.setTypeface(hl.o());
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xpaVar.setGravity(i3 | 16);
        xpaVar.setEllipsizeByGradient(true);
        xpaVar.l(user.first_name, false);
        if (user.scam) {
            xpaVar.i(xrb.f1);
        } else if (user.fake) {
            xpaVar.i(xrb.g1);
        } else if (user.verified) {
            Drawable e = b00.e(context, 2131232818);
            int i11 = xrb.z9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vsb.x(xpaVar, e, i11, null, mode);
            Drawable e2 = b00.e(context, 2131232819);
            vsb.x(xpaVar, e2, xrb.A9, null, mode);
            xpaVar.i(new jn2(e, e2));
        }
        TextView textView = new TextView(context);
        vsb.X(textView, xrb.m5, null);
        tn8.w(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (xd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new sd(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(xd6.M0(2131748081, null).concat("  "));
        gn2 gn2Var = new gn2(2131230878, 0);
        gn2Var.n = 1;
        gn2Var.c(hl.M(10.0f));
        valueOf.setSpan(gn2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = xd6.a0;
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
        frameLayout.addView(xpaVar, rwe.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = xd6.a0;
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
        frameLayout.addView(textView, rwe.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (xd6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(v86Var, rwe.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (jfc.B(user)) {
            rb0Var.p = 0.8f;
            rb0Var.f(12);
            r5 = 0;
            de0Var.n(null, null, rb0Var, user);
        } else {
            r5 = 0;
            rb0Var.p = 1.0f;
            eVar.getCurrentAccount();
            rb0Var.q(user);
            de0Var.g(user, rb0Var);
        }
        alertDialog$Builder.j(xd6.M0(2131744564, r5), new td(runnable, (byte) 0));
        alertDialog$Builder.g(xd6.M0(2131752562, r5), r5);
        eVar.showDialog(idVar, false, new ud(runnable2, (byte) 0));
        v86Var.setText(hl.O2(xd6.M0(2131752869, r5), -1, 0, new vd(idVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static pdd o(Activity activity, oh7 oh7Var, trb trbVar) {
        if (activity == null) {
            return null;
        }
        pdd pddVar = new pdd(activity, trbVar);
        Object obj = pddVar.b;
        ((nx0) obj).w0 = false;
        kt7 kt7Var = new kt7(activity, trbVar);
        kt7Var.setTextOffset(hl.M(10.0f));
        kt7Var.setItemCount(5);
        kt7 kt7Var2 = new kt7(activity, trbVar);
        kt7Var2.setItemCount(5);
        kt7Var2.setTextOffset(-hl.M(10.0f));
        kt7 kt7Var3 = new kt7(activity, trbVar);
        kt7Var3.setItemCount(5);
        kt7Var3.setTextOffset(-hl.M(24.0f));
        ai aiVar = new ai(activity, kt7Var, kt7Var2, kt7Var3, (byte) 6);
        aiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        aiVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(xd6.M0(2131752089, null));
        se4.x(textView, xrb.j5, trbVar, 1, 20.0f);
        frameLayout.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        aiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        xb xbVar = new xb(activity, (byte) 7);
        linearLayout.addView(kt7Var, rwe.l(0.25f, 0, 270));
        kt7Var.setMinValue(1);
        kt7Var.setMaxValue(31);
        kt7Var.setWrapSelectorWheel(false);
        kt7Var.setFormatter(new bg((byte) 11));
        rf rfVar = new rf(kt7Var, kt7Var2, kt7Var3, (byte) 2);
        kt7Var.setOnValueChangedListener(rfVar);
        kt7Var2.setMinValue(0);
        kt7Var2.setMaxValue(11);
        kt7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(kt7Var2, rwe.l(0.5f, 0, 270));
        kt7Var2.setFormatter(new bg((byte) 12));
        kt7Var2.setOnValueChangedListener(rfVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        kt7Var3.setMinValue(i);
        kt7Var3.setMaxValue(i2);
        kt7Var3.setWrapSelectorWheel(false);
        kt7Var3.setFormatter(new bg((byte) 13));
        linearLayout.addView(kt7Var3, rwe.l(0.25f, 0, 270));
        kt7Var3.setOnValueChangedListener(rfVar);
        kt7Var.setValue(31);
        kt7Var2.setValue(12);
        kt7Var3.setValue(i2);
        b(kt7Var, kt7Var2, kt7Var3);
        xbVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        xbVar.setGravity(17);
        vsb.X(xbVar, xrb.Ji, trbVar);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hl.o());
        xbVar.setText(xd6.M0(2131748811, null));
        int M = hl.M(8.0f);
        int i3 = xrb.Fi;
        int v0 = xrb.v0(i3, trbVar);
        int i4 = xrb.Hi;
        int v02 = xrb.v0(i4, trbVar);
        hf0 i0 = xrb.i0(M, M, M, M, v0, v02, v02);
        rsb M2 = vsb.M(i3);
        rsb M3 = vsb.M(i4);
        xbVar.setBackground(i0);
        vsb.j(xbVar, i0, M2, M3, trbVar);
        aiVar.addView(xbVar, rwe.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new xf(kt7Var, kt7Var2, kt7Var3, calendar, oh7Var, pddVar, (byte) 2));
        ((nx0) obj).O = aiVar;
        return pddVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, m01 m01Var, TLRPC.WebPage webPage, trb trbVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof cv1) {
                j = ((cv1) eVar).y8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, m01Var, webPage, trbVar);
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
        if (eVar.getParentActivity() != null && user != null && !jfc.z(user) && wec.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = xd6.M0(2131743256, null);
                a0 = xd6.a0("VideoCallAlert", null, 2131743257, jfc.r(user));
            } else {
                M0 = xd6.M0(2131752604, null);
                a0 = xd6.a0("CallAlert", null, 2131752605, jfc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            lq7.i(textView);
            vsb.X(textView, xrb.j5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (xd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(hl.T2(a0));
            rb0 rb0Var = new rb0((trb) null);
            rb0Var.s(hl.M(12.0f));
            rb0Var.p = 1.0f;
            eVar.getCurrentAccount();
            rb0Var.q(user);
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(hl.M(20.0f));
            de0Var.g(user, rb0Var);
            if (xd6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(de0Var, rwe.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            se4.x(textView2, xrb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (xd6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = xd6.a0;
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
            frameLayout.addView(textView2, rwe.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (xd6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, rwe.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(xd6.M0(2131752607, null), new bh(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, trb trbVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = ef7.s1(i).g3;
        if ((i2 & 1) != 0) {
            b00.s(null, 2131748432, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            b00.s(null, 2131748434, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            b00.s(null, 2131748430, arrayList, 3, arrayList2);
        }
        arrayList.add(xd6.M0(2131748433, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        alertDialog$Builder.a.S = xd6.M0(2131748431, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            x59 x59Var = new x59(activity, trbVar);
            x59Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
            x59Var.setTag(Integer.valueOf(i3));
            a(x59Var, xrb.g7, xrb.E5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (qia.l0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            x59Var.b(charSequence, z2);
            int i4 = xrb.i6;
            hf0 f0 = xrb.f0(xrb.w0(null, i4, false), 2, -1);
            rsb M = vsb.M(i4);
            x59Var.setBackground(f0);
            vsb.j(x59Var, f0, null, M, null);
            linearLayout.addView(x59Var);
            x59Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        }
        id o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.mh7 r37, defpackage.trb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, mh7, trb):void");
    }

    public static void q0(int i, trb trbVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, eVar.getParentActivity());
            String M0 = xd6.M0(2131743563, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            if (i == 1) {
                idVar.U = xd6.M0(2131751044, null);
            } else if (i == 2) {
                idVar.U = xd6.M0(2131751056, null);
            } else if (i == 3) {
                idVar.U = xd6.M0(2131751050, null);
            } else if (i == 4) {
                idVar.U = xd6.M0(2131751043, null);
            } else if (i == 5) {
                idVar.U = xd6.M0(2131751055, null);
            } else if (i == 6) {
                idVar.U = xd6.M0(2131751049, null);
            } else if (i == 7) {
                idVar.U = xd6.M0(2131751047, null);
            } else if (i == 8) {
                idVar.U = xd6.M0(2131751048, null);
            } else if (i == 9) {
                idVar.U = xd6.M0(2131751039, null);
            } else if (i == 10) {
                idVar.U = xd6.M0(2131751051, null);
            } else if (i == 11) {
                idVar.U = xd6.M0(2131751040, null);
            } else if (i == 12) {
                idVar.U = xd6.M0(2131751052, null);
            } else if (i == 13) {
                idVar.U = xd6.M0(2131751037, null);
            } else if (i == 14) {
                idVar.U = xd6.M0(2131751038, null);
            } else if (i == 15) {
                idVar.U = xd6.M0(2131751045, null);
            } else if (i == 16) {
                idVar.U = xd6.M0(2131751046, null);
            } else if (i == 17) {
                idVar.U = xd6.M0(2131751057, null);
            } else if (i == 18) {
                idVar.U = xd6.M0(2131751058, null);
            } else if (i == 19) {
                idVar.U = xd6.M0(2131751053, null);
            } else if (i == 20) {
                idVar.U = xd6.M0(2131751054, null);
            } else if (i == 21) {
                idVar.U = xd6.M0(2131751041, null);
            } else if (i == 22) {
                idVar.U = xd6.M0(2131751042, null);
            }
            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
            eVar.showDialog(idVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, mh7 mh7Var) {
        trb trbVar;
        if (eVar != null) {
            trbVar = eVar.getResourceProvider();
        } else {
            trbVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, mh7Var, trbVar);
    }

    public static id r0(e eVar, String str, String str2, trb trbVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            id idVar = L(eVar.getParentActivity(), str, str2, null, null, trbVar).a;
            eVar.showDialog(idVar);
            return idVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.mh7 r53, final defpackage.trb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, mh7, trb):void");
    }

    public static id s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        id M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.c(-1)) != null) {
            vsb.X(textView, xrb.q7, null);
        }
        return M;
    }

    public static id t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, trb trbVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = ef7.s1(wec.t0).X3;
        final String p = ls7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = uv6.g("color_", p, sharedPreferences, -16776961);
            } else if (ig3.y(j)) {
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
        LinearLayout l = se4.l(activity, 1);
        String[] strArr = {xd6.M0(2131751969, null), xd6.M0(2131751974, null), xd6.M0(2131751963, null), xd6.M0(2131751975, null), xd6.M0(2131751976, null), xd6.M0(2131751977, null), xd6.M0(2131751965, null), xd6.M0(2131751970, null), xd6.M0(2131751964, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            x59 x59Var = new x59(activity, trbVar);
            x59Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
            x59Var.setTag(Integer.valueOf(i4));
            int i5 = vob.e[i4];
            x59Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == vob.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            x59Var.b(str, z);
            l.addView(x59Var);
            x59Var.setOnClickListener(new nf(l, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        String M0 = xd6.M0(2131748735, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(xd6.M0(2131745270, null), new fd() {
            @Override
            public final void u(id idVar2, int i6) {
                SharedPreferences.Editor edit = ef7.s1(wec.t0).X3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(b00.i("color_", p), iArr2[0]);
                    ls7.n(wec.t0).f(j3, j2);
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
                    ls7.n(wec.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(xd6.M0(2131748734, null), new lf(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(xd6.M0(2131751557, null), new o(p, runnable, (byte) 5));
        }
        return idVar;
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
        String M0 = xd6.M0(2131751745, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.a0("ContactNotRegistered", null, 2131751746, wv2.m(0, str, str2));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131748920, null), new ze((byte) 0, str3, eVar));
        eVar.showDialog(idVar);
    }

    public static id u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = xd6.M0(2131689472, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = str;
        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
        if (z) {
            alertDialog$Builder.g(xd6.M0(2131743468, null), new qg(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final oh7 oh7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = xrb.L5;
        alertDialog$Builder.l(2131624120, 72, xrb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = hl.T2(xd6.M0(2131751731, null));
        alertDialog$Builder.j(xd6.M0(2131751730, null), new fd() {
            @Override
            public final void u(id idVar, int i2) {
                byte b = r2;
                oh7 oh7Var2 = oh7Var;
                switch (b) {
                    case 0:
                        oh7Var2.a(1);
                        return;
                    default:
                        oh7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(xd6.M0(2131751729, null), new fd() {
            @Override
            public final void u(id idVar, int i2) {
                byte b = r2;
                oh7 oh7Var2 = oh7Var;
                switch (b) {
                    case 0:
                        oh7Var2.a(1);
                        return;
                    default:
                        oh7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, kt7Var2.getValue());
        calendar.set(1, kt7Var3.getValue());
        kt7Var.setMinValue(1);
        kt7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, bf bfVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final kt7 kt7Var = new kt7(context, null);
        final kt7 kt7Var2 = new kt7(context, null);
        final kt7 kt7Var3 = new kt7(context, null);
        linearLayout.addView(kt7Var2, rwe.l(0.3f, 0, -2));
        kt7Var2.setOnScrollListener(new ht7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                kt7 kt7Var4 = kt7Var3;
                kt7 kt7Var5 = kt7Var;
                kt7 kt7Var6 = kt7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            jj.d(kt7Var6, kt7Var5, kt7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            jj.d(kt7Var6, kt7Var5, kt7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            jj.d(kt7Var6, kt7Var5, kt7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        kt7Var.setMinValue(0);
        kt7Var.setMaxValue(11);
        linearLayout.addView(kt7Var, rwe.l(0.3f, 0, -2));
        kt7Var.setFormatter(new e((byte) 22));
        kt7Var.setOnValueChangedListener(new rf(kt7Var2, kt7Var, kt7Var3, (byte) 0));
        kt7Var.setOnScrollListener(new ht7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                kt7 kt7Var4 = kt7Var3;
                kt7 kt7Var5 = kt7Var;
                kt7 kt7Var6 = kt7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            jj.d(kt7Var6, kt7Var5, kt7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            jj.d(kt7Var6, kt7Var5, kt7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            jj.d(kt7Var6, kt7Var5, kt7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        kt7Var3.setMinValue(i + i7);
        kt7Var3.setMaxValue(i2 + i7);
        kt7Var3.setValue(i7 + i3);
        linearLayout.addView(kt7Var3, rwe.l(0.4f, 0, -2));
        kt7Var3.setOnValueChangedListener(new rf(kt7Var2, kt7Var, kt7Var3, (byte) 1));
        kt7Var3.setOnScrollListener(new ht7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                kt7 kt7Var4 = kt7Var3;
                kt7 kt7Var5 = kt7Var;
                kt7 kt7Var6 = kt7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            jj.d(kt7Var6, kt7Var5, kt7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            jj.d(kt7Var6, kt7Var5, kt7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            jj.d(kt7Var6, kt7Var5, kt7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(kt7Var2, kt7Var, kt7Var3);
        if (z) {
            d(kt7Var2, kt7Var, kt7Var3);
        }
        if (i4 != -1) {
            kt7Var2.setValue(i4);
            kt7Var.setValue(i5);
            kt7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(xd6.M0(2131745270, null), new sf(z, kt7Var2, kt7Var, kt7Var3, bfVar));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, hj hjVar) {
        Object obj;
        int i;
        if (context == null) {
            return;
        }
        int w0 = xrb.w0(null, xrb.j5, false);
        int w02 = xrb.w0(null, xrb.h5, false);
        xrb.w0(null, xrb.Aj, false);
        xrb.w0(null, xrb.Ej, false);
        xrb.w0(null, xrb.E8, false);
        xrb.w0(null, xrb.G8, false);
        xrb.w0(null, xrb.i6, false);
        int w03 = xrb.w0(null, xrb.Ji, false);
        int w04 = xrb.w0(null, xrb.Fi, false);
        int w05 = xrb.w0(null, xrb.Hi, false);
        pdd pddVar = new pdd(context, (trb) null);
        Object obj2 = pddVar.b;
        ((nx0) obj2).w0 = false;
        kt7 kt7Var = new kt7(context, null);
        kt7Var.setTextColor(w0);
        kt7Var.setTextOffset(hl.M(10.0f));
        kt7Var.setItemCount(5);
        kt7 kt7Var2 = new kt7(context, null);
        kt7Var2.setItemCount(5);
        kt7Var2.setTextColor(w0);
        kt7Var2.setTextOffset(-hl.M(10.0f));
        kt7 kt7Var3 = new kt7(context, null);
        kt7Var3.setItemCount(5);
        kt7Var3.setTextColor(w0);
        kt7Var3.setTextOffset(-hl.M(34.0f));
        ai aiVar = new ai(context, kt7Var, kt7Var2, kt7Var3, (byte) 2);
        aiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        aiVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        frameLayout.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        aiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        xb xbVar = new xb(context, (byte) 2);
        linearLayout.addView(kt7Var, rwe.l(0.5f, 0, 270));
        kt7Var.setMinValue(0);
        kt7Var.setMaxValue(365);
        kt7Var.setWrapSelectorWheel(false);
        kt7Var.setFormatter(new e((byte) 25));
        ie ieVar = new ie(kt7Var, kt7Var2, kt7Var3, (byte) 1);
        kt7Var.setOnValueChangedListener(ieVar);
        kt7Var2.setMinValue(0);
        kt7Var2.setMaxValue(23);
        linearLayout.addView(kt7Var2, rwe.l(0.2f, 0, 270));
        kt7Var2.setFormatter(new e((byte) 26));
        kt7Var2.setOnValueChangedListener(ieVar);
        kt7Var3.setMinValue(0);
        kt7Var3.setMaxValue(59);
        kt7Var3.setValue(0);
        kt7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(kt7Var3, rwe.l(0.3f, 0, 270));
        kt7Var3.setOnValueChangedListener(ieVar);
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
                kt7Var3.setValue(calendar.get(12));
                kt7Var2.setValue(calendar.get(11));
                kt7Var.setValue(timeInMillis);
            }
        } else {
            obj = obj2;
            i = w04;
        }
        g(null, null, 0L, 0L, 0, kt7Var, kt7Var2, kt7Var3);
        xbVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hl.o());
        int M = hl.M(8.0f);
        xbVar.setBackgroundDrawable(xrb.i0(M, M, M, M, i, w05, w05));
        xbVar.setText(str2);
        aiVar.addView(xbVar, rwe.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new xf(kt7Var, kt7Var2, kt7Var3, calendar, hjVar, pddVar, (byte) 0));
        nx0 nx0Var = (nx0) obj;
        nx0Var.O = aiVar;
        nx0Var.show();
        nx0Var.t0(w02);
        nx0Var.K(w02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.a77 r51, final android.util.SparseArray[] r52, final defpackage.v67 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.jm1 r58, final defpackage.trb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, a77, android.util.SparseArray[], v67, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, jm1, trb):void");
    }

    public static id z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = xd6.M0(2131748463, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131748464, null);
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131748466, null), new pd(launchActivity, (byte) 2));
        return idVar;
    }
}
