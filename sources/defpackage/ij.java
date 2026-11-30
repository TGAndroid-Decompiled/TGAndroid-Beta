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
public abstract class ij {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static hd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder T2 = gl.T2(sc6.M0(2131747023, null));
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = T2;
        int i = pqb.L5;
        alertDialog$Builder.l(2131624122, 72, pqb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(sc6.M0(2131747019, null), new ne(activity, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131751729, null), null);
        return hdVar;
    }

    public static hd B(Activity activity, boolean z, TLRPC.User user, lg7 lg7Var, kqb kqbVar) {
        int i;
        int i2;
        int w0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {sc6.M0(2131745337, null), sc6.M0(2131745336, null), sc6.M0(2131745335, null), sc6.M0(2131745334, null)};
        LinearLayout m = ks2.m(activity, 1);
        m.setPadding(0, 0, 0, gl.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(sc6.M0(2131748590, null));
        } else if (user != null) {
            textView.setText(sc6.a0(null, null, 2131748587, cec.k(user, true)));
        } else {
            textView.setText(sc6.M0(2131748588, null));
        }
        nrb.X(textView, pqb.j5, kqbVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (sc6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        m.addView(textView, que.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            r49 r49Var = new r49(activity, kqbVar);
            r49Var.d = (byte) 42;
            r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            r49Var.setTag(Integer.valueOf(i5));
            a(r49Var, pqb.g7, pqb.E5, kqbVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            r49Var.b(str, z2);
            m.addView(r49Var);
            r49Var.setOnClickListener(new mf(iArr, m));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = sc6.M0(2131748589, null);
        } else {
            int i6 = pqb.L5;
            if (kqbVar != null) {
                w0 = kqbVar.f(i6);
            } else {
                w0 = pqb.w0(null, i6, false);
            }
            hdVar.c0 = new bha(activity, 0);
            hdVar.d0 = w0;
            hdVar.e0 = -1;
            if (kqbVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(sc6.M0(2131745179, null), new o(iArr, lg7Var, (byte) 7));
        alertDialog$Builder.h(sc6.M0(2131752562, null), null);
        return hdVar;
    }

    public static nx0 C(final long j, final long j2, final kqb kqbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        nx0 i = km8.i(eVar.getParentActivity(), false, 1, kqbVar);
        i.P = sc6.M0(2131747643, null);
        i.Q = true;
        CharSequence[] charSequenceArr = {sc6.a0("MuteFor", null, 2131748058, sc6.G(1, "Hours", new Object[0])), sc6.a0("MuteFor", null, 2131748058, sc6.G(8, "Hours", new Object[0])), sc6.a0("MuteFor", null, 2131748058, sc6.G(2, "Days", new Object[0])), sc6.M0(2131748059, null)};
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
                dr7.n(pdc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (e31.a(eVar2)) {
                    e31.z(eVar2, i3, 0, kqbVar).j();
                }
            }
        };
        i.M = charSequenceArr;
        i.L = onClickListener;
        return i;
    }

    public static void D(Context context, kqb kqbVar, gj gjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = pqb.j5;
        if (kqbVar != null) {
            w0 = kqbVar.f(i);
            w02 = kqbVar.f(pqb.h5);
            kqbVar.f(pqb.Aj);
            kqbVar.f(pqb.Ej);
            kqbVar.f(pqb.E8);
            kqbVar.f(pqb.G8);
            kqbVar.f(pqb.i6);
            w03 = kqbVar.f(pqb.Ji);
            w04 = kqbVar.f(pqb.Fi);
            w05 = kqbVar.f(pqb.Hi);
        } else {
            w0 = pqb.w0(null, i, false);
            w02 = pqb.w0(null, pqb.h5, false);
            pqb.w0(null, pqb.Aj, false);
            pqb.w0(null, pqb.Ej, false);
            pqb.w0(null, pqb.E8, false);
            pqb.w0(null, pqb.G8, false);
            pqb.w0(null, pqb.i6, false);
            w03 = pqb.w0(null, pqb.Ji, false);
            w04 = pqb.w0(null, pqb.Fi, false);
            w05 = pqb.w0(null, pqb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        wbd wbdVar = new wbd(context, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        vi viVar = new vi(context, kqbVar, iArr);
        viVar.setMinValue(0);
        viVar.setMaxValue(20);
        viVar.setTextColor(w0);
        viVar.setValue(0);
        viVar.setFormatter(new og(iArr, (byte) 1));
        qi qiVar = new qi(context, viVar, (byte) 1);
        qiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        qiVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131748056, null));
        textView.setTextColor(w0);
        ks2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        qiVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        wb wbVar = new wb(context, (byte) 6);
        linearLayout.addView(viVar, que.l(1.0f, 0, 270));
        viVar.setOnValueChangedListener(new ag((byte) 18));
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int M = gl.M(8.0f);
        wbVar.setBackgroundDrawable(pqb.i0(M, M, M, M, i2, i3, i3));
        wbVar.setText(sc6.M0(2131753851, null));
        qiVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
        wbVar.setOnClickListener(new bg(iArr, viVar, gjVar, wbdVar, (byte) 2));
        nx0 nx0Var = (nx0) wbdVar.b;
        nx0Var.O = qiVar;
        nx0Var.show();
        nx0Var.s0(w02);
        nx0Var.K(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = pqb.L5;
        hashMap.put("info1", Integer.valueOf(pqb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(pqb.w0(null, i, false)));
        alertDialog$Builder.l(2131624110, 52, pqb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        hdVar.X = true;
        alertDialog$Builder.j(sc6.M0(2131751998, null), null);
        hdVar.U = str2;
        return alertDialog$Builder;
    }

    public static hd F(Activity activity, long j, final long j2, int i, final Runnable runnable, kqb kqbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ce7.s1(pdc.t0).X3;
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
            charSequenceArr = new String[]{sc6.M0(2131747599, null), sc6.M0(2131747601, null), sc6.M0(2131747600, null), sc6.M0(2131747602, null), sc6.M0(2131747598, null)};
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
                charSequenceArr2[0] = sc6.M0(2131747601, null);
                charSequenceArr2[1] = sc6.M0(2131747600, null);
                charSequenceArr2[c] = sc6.M0(2131747602, null);
                charSequenceArr2[3] = sc6.M0(2131747598, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = sc6.M0(2131747601, null);
            charSequenceArr22[1] = sc6.M0(2131747600, null);
            charSequenceArr22[c] = sc6.M0(2131747602, null);
            charSequenceArr22[3] = sc6.M0(2131747598, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = ks2.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, kqbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            r49 r49Var = new r49(activity, kqbVar);
            r49Var.setPadding(gl.M(4.0f), i7, gl.M(4.0f), i7);
            r49Var.setTag(Integer.valueOf(i8));
            a(r49Var, pqb.g7, pqb.E5, kqbVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            r49Var.b(charSequence, z);
            m.addView(r49Var);
            r49Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ce7.s1(pdc.t0).X3.edit();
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
                        dr7.n(pdc.t0).f(j4, j2);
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
                        dr7.n(pdc.t0).g(i13);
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
        String M0 = sc6.M0(2131747625, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(sc6.M0(2131752562, null), null);
        return hdVar;
    }

    public static void G(int i, long j, g63 g63Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            mg mgVar = new mg(i, j, g63Var, context, photo);
            nx0 nx0Var = new nx0(1, (kqb) g63Var, context, true);
            nx0Var.J();
            nx0Var.P = sc6.M0(2131745931, null);
            nx0Var.Q = true;
            ng ngVar = new ng(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, g63Var, mgVar, (byte) 0);
            nx0Var.M = new CharSequence[]{sc6.M0(2131745940, null), sc6.M0(2131745946, null), sc6.M0(2131745939, null), sc6.M0(2131745948, null), sc6.M0(2131745945, null), sc6.M0(2131745943, null), sc6.M0(2131745942, null), sc6.M0(2131745944, null)};
            nx0Var.N = new int[]{2131232103, 2131232343, 2131232346, 2131232076, 2131232342, 2131232345, 2131232347, 2131232344};
            nx0Var.L = ngVar;
            nx0Var.show();
        }
    }

    public static wbd H(final Context context, final long j, long j2, int i, boolean z, final gj gjVar, Runnable runnable, fj fjVar, kqb kqbVar) {
        int i2;
        ViewGroup viewGroup;
        Context context2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        boolean[] zArr;
        cs7 cs7Var;
        long j3;
        int i3;
        r7 r7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        Calendar calendar;
        boolean[] zArr3;
        int i4;
        int i5;
        ViewGroup viewGroup2;
        String[] strArr2;
        int[] iArr2;
        r7 r7Var2;
        TextView textView2;
        TextView textView3;
        va7 va7Var;
        nx0 nx0Var;
        final r7 r7Var3;
        int i6;
        View view;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        int i7;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = pdc.h(pdc.t0).e();
        final wbd wbdVar = new wbd(context, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        cs7 cs7Var2 = new cs7(context, kqbVar);
        int i8 = fjVar.a;
        int i9 = fjVar.c;
        int i10 = fjVar.b;
        cs7Var2.setTextColor(i8);
        cs7Var2.setTextOffset(gl.M(10.0f));
        cs7Var2.setItemCount(5);
        final ?? cs7Var3 = new cs7(context, kqbVar);
        cs7Var3.setWrapSelectorWheel(true);
        cs7Var3.setAllItemsCount(24);
        cs7Var3.setItemCount(5);
        cs7Var3.setTextColor(i8);
        cs7Var3.setTextOffset(-gl.M(10.0f));
        final ?? cs7Var4 = new cs7(context, kqbVar);
        cs7Var4.setWrapSelectorWheel(true);
        cs7Var4.setAllItemsCount(60);
        cs7Var4.setItemCount(5);
        cs7Var4.setTextColor(i8);
        cs7Var4.setTextOffset(-gl.M(34.0f));
        ?? frameLayout3 = new FrameLayout(context);
        ?? zhVar = new zh(context, cs7Var2, cs7Var3, cs7Var4, (byte) 1);
        zhVar.setClipToPadding(false);
        zhVar.setClipChildren(false);
        zhVar.setOrientation(1);
        frameLayout3.addView(zhVar, que.c(-1.0f, -1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout3.addView(frameLayout4, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        zhVar.addView(frameLayout5, que.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            i2 = 0;
            textView4.setText(sc6.M0(2131745234, null));
        } else {
            i2 = 0;
            textView4.setText(sc6.M0(2131745579, null));
        }
        textView4.setTextColor(i8);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(gl.o());
        frameLayout5.addView(textView4, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[i2] = true;
        if (!fg3.D(j) || j == e || (X1 = ce7.s1(pdc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            viewGroup = zhVar;
            context2 = context;
            frameLayout = frameLayout5;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            cs7Var = cs7Var2;
            j3 = e;
            i3 = -1;
            r7Var = null;
        } else {
            String k = cec.k(X1, true);
            if (k.length() > 10) {
                i7 = i2;
                k = k.substring(i7, 10).concat("…");
            } else {
                i7 = i2;
            }
            String str = k;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            viewGroup = zhVar;
            cs7Var = cs7Var2;
            j3 = e;
            i3 = -1;
            r7 r7Var4 = new r7(context, null, 0, fjVar.a, false, kqbVar);
            context2 = context;
            r7Var4.setLongClickEnabled(i7);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(2131231250);
            r7Var4.setBackground(pqb.f0(i9, 1, -1));
            frameLayout = frameLayout5;
            frameLayout.addView(r7Var4, que.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, sc6.a0(null, null, 2131745570, str));
            r7Var4.setContentDescription(sc6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, fjVar, (byte) 13));
            zArr2 = zArr;
            r7Var.setDelegate(new he(gjVar, zArr2, wbdVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        ?? imageView = new ImageView(context2);
        final j49 j49Var = new j49(2131624111, gl.M(24.0f), gl.M(24.0f), true, null);
        j49Var.E(true);
        j49Var.h = true;
        j49Var.start();
        j49Var.H(40);
        j49Var.K(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(j49Var);
        imageView.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(pqb.f0(i9, 1, i3));
        frameLayout.addView(imageView, que.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ViewGroup viewGroup3 = viewGroup;
        viewGroup3.addView((View) linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final wb wbVar = new wb(context2, (byte) 1);
        linearLayout.addView(cs7Var, que.l(0.5f, 0, 270));
        cs7Var.setMinValue(0);
        cs7Var.setMaxValue(365);
        cs7Var.setWrapSelectorWheel(false);
        cs7Var.setFormatter(new e((byte) 18));
        final cs7 cs7Var5 = cs7Var;
        final long j4 = j3;
        as7 as7Var = new as7() {
            @Override
            public final void i(cs7 cs7Var6, int i11) {
                int i12;
                if (j4 == j) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                ij.g(wb.this, null, 0L, 0L, i12, cs7Var5, cs7Var3, cs7Var4);
            }
        };
        cs7Var5.setOnValueChangedListener(as7Var);
        cs7Var3.setMinValue(0);
        cs7Var3.setMaxValue(23);
        linearLayout.addView(cs7Var3, que.l(0.2f, 0, 270));
        cs7Var3.setFormatter(new e((byte) 20));
        cs7Var3.setOnValueChangedListener(as7Var);
        cs7Var4.setMinValue(0);
        cs7Var4.setMaxValue(59);
        cs7Var4.setValue(0);
        cs7Var4.setFormatter(new e((byte) 21));
        linearLayout.addView(cs7Var4, que.l(0.3f, 0, 270));
        cs7Var4.setOnValueChangedListener(as7Var);
        if (j2 > 0 && j2 != 2147483646) {
            long j5 = 1000 * j2;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                cs7Var4.setValue(calendar2.get(12));
                cs7Var3.setValue(calendar2.get(11));
                cs7Var5 = cs7Var5;
                cs7Var5.setValue(timeInMillis);
            } else {
                cs7Var5 = cs7Var5;
            }
        }
        final boolean[] zArr5 = {true};
        g(wbVar, null, 0L, 0L, j4 == j ? 1 : 0, cs7Var5, cs7Var3, cs7Var4);
        if (ConnectionsManager.getInstance(pdc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, 300, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{sc6.M0(2131748246, null), "Every minute", "Every 5 minutes", sc6.M0(2131748248, null), sc6.M0(2131748245, null), sc6.M0(2131748249, null), sc6.M0(2131748247, null), sc6.M0(2131748251, null), sc6.M0(2131748250, null), sc6.M0(2131748244, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{sc6.M0(2131748246, null), sc6.M0(2131748248, null), sc6.M0(2131748245, null), sc6.M0(2131748249, null), sc6.M0(2131748247, null), sc6.M0(2131748251, null), sc6.M0(2131748250, null), sc6.M0(2131748244, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i4 = i10;
            i5 = 0;
            viewGroup2 = viewGroup3;
            strArr2 = strArr;
            iArr2 = iArr;
            r7Var2 = r7Var;
            textView2 = textView;
            textView3 = textView2;
            va7Var = textView3;
        } else {
            ?? frameLayout6 = new FrameLayout(context2);
            int v = pqb.v(i10, pqb.p1(0.075f, i8));
            String[] strArr3 = strArr;
            int p1 = pqb.p1(0.1f, i8);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i8);
            i5 = 0;
            textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
            int M = gl.M(14.0f);
            int v2 = pqb.v(v, p1);
            textView3.setBackground(pqb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i4 = i10;
            strArr2 = strArr3;
            va7 va7Var2 = new va7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            va7Var2.run();
            frameLayout6.addView(textView3, que.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ViewGroup viewGroup4 = viewGroup3;
            viewGroup4.addView((View) frameLayout6, que.o(-1, -2));
            r7Var2 = r7Var;
            va7Var = va7Var2;
            textView2 = frameLayout6;
            viewGroup2 = viewGroup4;
        }
        wbVar.setPadding(gl.M(34.0f), i5, gl.M(34.0f), i5);
        wbVar.setGravity(17);
        wbVar.setTextColor(fjVar.g);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int i11 = fjVar.h;
        float[] fArr = new float[1];
        fArr[i5] = 24.0f;
        wbVar.setBackground(gqb.e(i11, fArr));
        viewGroup2.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
        int i12 = i4;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        wbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                zArr5[0] = false;
                if (j4 == j) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                cs7 cs7Var6 = cs7Var5;
                ci ciVar = cs7Var3;
                di diVar = cs7Var4;
                boolean g = ij.g(null, null, 0L, 0L, i13, cs7Var6, ciVar, diVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, cs7Var6.getValue());
                calendar4.set(11, ciVar.getValue());
                calendar4.set(12, diVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z2 = zArr6[0];
                gjVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z2);
                ((nx0) wbdVar.b).y0.run();
            }
        });
        nx0 nx0Var2 = (nx0) wbdVar.b;
        nx0Var2.O = frameLayout3;
        nx0Var2.show();
        nx0Var2.setOnDismissListener(new vf(runnable, zArr5));
        nx0Var2.s0(i12);
        nx0Var2.K(i12);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            r7Var3 = r7Var2;
            i6 = 1;
            view = imageView;
            nx0Var = nx0Var2;
            textView3.setOnClickListener(new xg(frameLayout2, kqbVar, nx0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (va7) va7Var));
        } else {
            nx0Var = nx0Var2;
            r7Var3 = r7Var2;
            i6 = 1;
            view = imageView;
        }
        final jh5[] jh5VarArr = new jh5[i6];
        final nx0 nx0Var3 = nx0Var;
        final boolean[] zArr7 = zArr3;
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                String M0;
                int i14;
                int i15;
                int i16;
                int i17;
                boolean[] zArr8 = zArr7;
                boolean z2 = zArr8[0];
                zArr8[0] = !z2;
                j49 j49Var2 = j49Var;
                int i18 = j49Var2.b0;
                if (!z2) {
                    if (i18 >= 40) {
                        j49Var2.H(0);
                    }
                    j49Var2.K(40);
                    j49Var2.start();
                } else {
                    if (i18 < 40) {
                        j49Var2.H(40);
                    }
                    j49Var2.K(80);
                    j49Var2.start();
                }
                jh5[] jh5VarArr2 = jh5VarArr;
                jh5 jh5Var = jh5VarArr2[0];
                if (jh5Var != null) {
                    jh5Var.f(true);
                    jh5VarArr2[0] = null;
                }
                ce7 s1 = ce7.s1(pdc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = ce7.s1(pdc.t0).M0(Long.valueOf(-j6));
                jh5 jh5Var2 = new jh5(context, 3);
                jh5VarArr2[0] = jh5Var2;
                jh5Var2.s();
                jh5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                jh5Var2.r(20.0f);
                jh5Var2.t(gl.M(12.0f), gl.M(4.0f), pqb.p1(0.25f, -16777216));
                if (fd2.V(M02)) {
                    if (zArr8[0]) {
                        i17 = 2131745574;
                    } else {
                        i17 = 2131745578;
                    }
                    M0 = sc6.M0(i17, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr8[0]) {
                            i15 = 2131745571;
                        } else {
                            i15 = 2131745575;
                        }
                        M0 = sc6.M0(i15, null);
                    } else {
                        if (zArr8[0]) {
                            i14 = 2131745573;
                        } else {
                            i14 = 2131745577;
                        }
                        M0 = sc6.a0(null, null, i14, cec.l(X12));
                    }
                } else {
                    if (zArr8[0]) {
                        i13 = 2131745572;
                    } else {
                        i13 = 2131745576;
                    }
                    M0 = sc6.M0(i13, null);
                }
                jh5Var2.u(M0);
                jh5Var2.d = 5000L;
                if (r7Var3 != null) {
                    i16 = 42;
                } else {
                    i16 = -8;
                }
                jh5Var2.o(1.0f, -(i16 + 20));
                jh5Var2.r0 = new tg(jh5Var2, (byte) 0);
                nx0 nx0Var4 = nx0Var3;
                nx0Var4.b.setClipToPadding(false);
                nx0Var4.b.setClipChildren(false);
                nx0Var4.b.addView(jh5Var2, que.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                jh5Var2.w();
            }
        });
        return wbdVar;
    }

    public static void I(Context context, long j, gj gjVar) {
        H(context, j, -1L, 0, false, gjVar, null, new fj(null), null);
    }

    public static void J(Context context, long j, gj gjVar, kqb kqbVar) {
        H(context, j, -1L, 0, false, gjVar, null, new fj(kqbVar), kqbVar);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, kqb kqbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        if (str == null) {
            str = sc6.M0(2131689472, null);
        }
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(str3, new sd(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static hd M(Context context, kqb kqbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = charSequence;
        alertDialog$Builder.j(str2, new sd(runnable, (byte) 4));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        return hdVar;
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
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, kqb kqbVar, pg7 pg7Var) {
        View view;
        Activity X = gl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        hd[] hdVarArr = new hd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = pqb.j5;
        nrb.X(editTextBoldCursor, i2, kqbVar);
        nrb.D(editTextBoldCursor, pqb.Oi, kqbVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(11.0f), gl.M(16.0f), gl.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.A(pqb.q6, kqbVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new ze(editTextBoldCursor, i, pg7Var, hdVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new fi(i, editTextBoldCursor));
        ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.p1(0.06f, pqb.v0(i2, kqbVar)));
        jrb K = nrb.K(0.06f, i2);
        editTextBoldCursor.setBackground(b0);
        nrb.j(editTextBoldCursor, b0, K, null, kqbVar);
        LinearLayout j = ck9.j(context, 1);
        j.addView((View) editTextBoldCursor, que.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new af((Object) editTextBoldCursor, i, pg7Var, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new e((byte) 19));
        hdVarArr[0] = hdVar;
        if (eVar != null) {
            gl.V2(X, eVar.getClassGuid());
        }
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        hdVar2.setOnDismissListener(new bf(editTextBoldCursor, eVar, X, (byte) 0));
        hdVarArr[0].setOnShowListener(new cf(editTextBoldCursor, (byte) 0));
        hdVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, kqb kqbVar, pg7 pg7Var) {
        O(context, eVar, sc6.M0(2131744448, null), sc6.M0(2131744455, null), sc6.M0(2131744429, null), null, 12, sc6.M0(2131751710, null), kqbVar, pg7Var);
    }

    public static wbd Q(Context context, long j, final gj gjVar, kqb kqbVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int w0 = pqb.w0(null, pqb.j5, false);
        int w02 = pqb.w0(null, pqb.h5, false);
        pqb.w0(null, pqb.Aj, false);
        pqb.w0(null, pqb.Ej, false);
        pqb.w0(null, pqb.E8, false);
        pqb.w0(null, pqb.G8, false);
        int i7 = pqb.i6;
        pqb.w0(null, i7, false);
        int w03 = pqb.w0(null, pqb.Ji, false);
        int w04 = pqb.w0(null, pqb.Fi, false);
        pqb.w0(null, pqb.Hi, false);
        if (context == null) {
            return null;
        }
        final wbd wbdVar = new wbd(context, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        final cs7 cs7Var = new cs7(context, kqbVar);
        cs7Var.setTextColor(w0);
        cs7Var.setTextOffset(gl.M(10.0f));
        cs7Var.setItemCount(5);
        final ?? cs7Var2 = new cs7(context, kqbVar);
        cs7Var2.setWrapSelectorWheel(true);
        cs7Var2.setAllItemsCount(24);
        cs7Var2.setItemCount(5);
        cs7Var2.setTextColor(w0);
        cs7Var2.setTextOffset(-gl.M(10.0f));
        final ?? cs7Var3 = new cs7(context, kqbVar);
        cs7Var3.setWrapSelectorWheel(true);
        cs7Var3.setAllItemsCount(60);
        cs7Var3.setItemCount(5);
        cs7Var3.setTextColor(w0);
        cs7Var3.setTextOffset(-gl.M(34.0f));
        zh zhVar = new zh(context, cs7Var, cs7Var2, cs7Var3, (byte) 7);
        zhVar.setOrientation(1);
        LinearLayout j2 = ck9.j(context, 1);
        zhVar.addView(j2, que.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131744019;
        } else {
            i2 = 2131746814;
        }
        textView.setText(sc6.M0(i2, null));
        textView.setTextColor(w0);
        ks2.t(textView, 1, 20.0f);
        j2.addView(textView, que.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        nrb.X(textView2, pqb.z6, kqbVar);
        ks2.r(14.0f, 1, 2131746813, textView2, null);
        j2.addView(textView2, que.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zhVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        xs2 xs2Var = ce7.s1(pdc.t0).l4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = xs2Var.g(timeUnit) << 1;
        final long g2 = ce7.s1(pdc.t0).l4.j.g(timeUnit) - 86400;
        final wb wbVar = new wb(context, (byte) 8);
        linearLayout.addView(cs7Var, que.l(0.5f, 0, 270));
        cs7Var.setMinValue(0);
        cs7Var.setMaxValue(365);
        cs7Var.setWrapSelectorWheel(false);
        cs7Var.setFormatter(new xd(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        as7 as7Var = new as7() {
            @Override
            public final void i(cs7 cs7Var4, int i9) {
                ij.g(wb.this, null, g, g2, i3, cs7Var, cs7Var2, cs7Var3);
            }
        };
        cs7Var.setOnValueChangedListener(as7Var);
        cs7Var2.setMinValue(0);
        cs7Var2.setMaxValue(23);
        linearLayout.addView((View) cs7Var2, que.l(0.2f, 0, 270));
        cs7Var2.setFormatter(new e((byte) 23));
        cs7Var2.setOnValueChangedListener(as7Var);
        cs7Var3.setMinValue(0);
        cs7Var3.setMaxValue(59);
        cs7Var3.setValue(0);
        cs7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) cs7Var3, que.l(0.3f, 0, 270));
        cs7Var3.setOnValueChangedListener(as7Var);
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
                cs7Var3.setValue(calendar.get(12));
                cs7Var2.setValue(calendar.get(11));
                cs7Var.setValue(timeInMillis);
            }
        } else {
            i4 = w02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(wbVar, null, g, g2, i3, cs7Var, cs7Var2, cs7Var3);
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        wbVar.setBackground(gqb.e(w04, 8.0f));
        zhVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        wbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i9;
                cs7 cs7Var4 = cs7Var;
                aj ajVar = cs7Var2;
                bj bjVar = cs7Var3;
                boolean g3 = ij.g(null, null, j4, j5, b, cs7Var4, ajVar, bjVar);
                long epochMilli = LocalDate.now().plusDays(cs7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, ajVar.getValue());
                calendar2.set(12, bjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                gjVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((nx0) wbdVar.b).y0.run();
            }
        });
        g1f.b(wbVar, 0.02f, 1.2f);
        wb wbVar2 = new wb(context, (byte) 9);
        wbVar2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748217;
        } else {
            i6 = 2131746811;
        }
        wbVar2.setText(sc6.M0(i6, null));
        wbVar2.setTextColor(w04);
        wbVar2.setTextSize(1, 14.0f);
        int M = gl.M(8.0f);
        int i10 = pqb.d6;
        int w05 = pqb.w0(null, i10, false);
        int w06 = pqb.w0(null, i5, false);
        hf0 i0 = pqb.i0(M, M, M, M, w05, w06, w06);
        jrb M2 = nrb.M(i10);
        jrb M3 = nrb.M(i5);
        wbVar2.setBackground(i0);
        nrb.j(wbVar2, i0, M2, M3, null);
        zhVar.addView(wbVar2, que.t(-1, 48, 83, 16, 0, 16, 16));
        wbVar2.setOnClickListener(new c0(zArr, gjVar, wbdVar, (byte) 3));
        g1f.b(wbVar2, 0.02f, 1.2f);
        nx0 nx0Var = (nx0) wbdVar.b;
        nx0Var.O = zhVar;
        nx0Var.show();
        nx0Var.setOnDismissListener(new h5(zArr));
        nx0Var.s0(i4);
        nx0Var.K(i4);
        return wbdVar;
    }

    public static hd R(e eVar, kqb kqbVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        s76 s76Var = new s76(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(sc6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new ui(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        s76Var.setText(spannableString);
        s76Var.setTextSize(1, 16.0f);
        nrb.G(s76Var, pqb.k5, kqbVar);
        nrb.C(s76Var, pqb.l5, kqbVar);
        s76Var.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
        s76Var.setMovementMethod(new cl((byte) 0));
        nrb.X(s76Var, pqb.j5, kqbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, eVar.getParentActivity());
        alertDialog$Builder.n(s76Var);
        String M0 = sc6.M0(2131753971, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(sc6.M0(2131753969, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        return hdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, kqb kqbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        alertDialog$Builder.a.S = sc6.M0(2131748333, null);
        cs7 cs7Var = new cs7(context, null);
        cs7Var.setMinValue(0);
        cs7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            cs7Var.setValue(i);
        } else if (i == 30) {
            cs7Var.setValue(16);
        } else if (i == 60) {
            cs7Var.setValue(17);
        } else if (i == 3600) {
            cs7Var.setValue(18);
        } else if (i == 86400) {
            cs7Var.setValue(19);
        } else if (i == 604800) {
            cs7Var.setValue(20);
        } else if (i == 0) {
            cs7Var.setValue(0);
        }
        cs7Var.setFormatter(new ag((byte) 8));
        alertDialog$Builder.n(cs7Var);
        alertDialog$Builder.g(sc6.M0(2131751311, null), new o(encryptedChat, cs7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, oqb oqbVar, nqb nqbVar) {
        nqb nqbVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        nrb.F(editTextBoldCursor, pqb.u5, pqb.v5, pqb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = sc6.M0(2131748004, null);
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131751710, null), new eu9((byte) 16));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(gl.T2(sc6.M0(2131751071, null)));
        } else {
            textView.setText(sc6.M0(2131751072, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(gl.M(23.0f), gl.M(12.0f), gl.M(23.0f), gl.M(6.0f));
        int i3 = pqb.j5;
        nrb.X(textView, i3, null);
        linearLayout.addView(textView, que.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        nrb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.A(pqb.G6, null);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, que.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new lh((byte) 0));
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
        if (nqbVar == null) {
            nqbVar2 = pqb.B0().i(false);
        } else {
            nqbVar2 = nqbVar;
        }
        if (nqbVar2 == null || (i2 = nqbVar2.c) == 0) {
            i2 = gl.q(pqb.r0())[0];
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
            str = uv6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        cf cfVar = new cf(editTextBoldCursor, (byte) 2);
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(cfVar);
        eVar.showDialog(hdVar);
        editTextBoldCursor.requestFocus();
        hdVar.c(-1).setOnClickListener(new mh(eVar, editTextBoldCursor, nqbVar, oqbVar, hdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, gfc gfcVar) {
        if (activity == null) {
            return;
        }
        int w0 = pqb.w0(null, pqb.j5, false);
        int w02 = pqb.w0(null, pqb.h5, false);
        pqb.w0(null, pqb.Aj, false);
        pqb.w0(null, pqb.Ej, false);
        pqb.w0(null, pqb.E8, false);
        pqb.w0(null, pqb.G8, false);
        pqb.w0(null, pqb.i6, false);
        pqb.w0(null, pqb.Ji, false);
        pqb.w0(null, pqb.Fi, false);
        pqb.w0(null, pqb.Hi, false);
        nx0 i4 = km8.i(activity, false, 1, null);
        i4.w0 = false;
        ?? cs7Var = new cs7(activity, null);
        zh zhVar = new zh(activity, cs7Var);
        zhVar.setOrientation(0);
        zhVar.setWeightSum(1.0f);
        cs7Var.setAllItemsCount(24);
        cs7Var.setItemCount(5);
        cs7Var.setTextColor(w0);
        cs7Var.setGravity(5);
        cs7Var.setTextOffset(-gl.M(12.0f));
        ?? cs7Var2 = new cs7(activity, null);
        cs7Var2.setWrapSelectorWheel(true);
        cs7Var2.setAllItemsCount(60);
        cs7Var2.setItemCount(5);
        cs7Var2.setTextColor(w0);
        cs7Var2.setGravity(3);
        cs7Var2.setTextOffset(gl.M(12.0f));
        final ig igVar = new ig(i2, i3, (yh) cs7Var, (ai) cs7Var2, i, zhVar);
        zhVar.addView((View) cs7Var, que.l(0.5f, 0, 270));
        cs7Var.setFormatter(new ag((byte) 9));
        cs7Var.setOnValueChangedListener(new as7() {
            @Override
            public final void i(cs7 cs7Var3, int i5) {
                byte b = r2;
                ig igVar2 = igVar;
                switch (b) {
                    case 0:
                        igVar2.a(Boolean.TRUE);
                        return;
                    default:
                        igVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        zhVar.addView((View) cs7Var2, que.l(0.5f, 0, 270));
        cs7Var2.setFormatter(new ag((byte) 10));
        cs7Var2.setOnValueChangedListener(new as7() {
            @Override
            public final void i(cs7 cs7Var3, int i5) {
                byte b = r2;
                ig igVar2 = igVar;
                switch (b) {
                    case 0:
                        igVar2.a(Boolean.TRUE);
                        return;
                    default:
                        igVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        igVar.a(Boolean.FALSE);
        bi biVar = new bi(activity, cs7Var, cs7Var2);
        biVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        biVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
        biVar.addView(zhVar, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        d51 d51Var = new d51(null, activity, true);
        d51Var.setRoundRadius(24);
        d51Var.i(sc6.M0(2131745392, null), false, true);
        d51Var.setOnClickListener(new g5(r1, (byte) 1));
        biVar.addView(d51Var, que.t(-1, 48, 0, 16, 12, 16, 12));
        i4.O = biVar;
        i4.show();
        i4.setOnDismissListener(new bf(gfcVar, cs7Var, cs7Var2, (byte) 1));
        i4.s0(w02);
        i4.K(w02);
        nx0[] nx0VarArr = {i4};
    }

    public static hd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, kqb kqbVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = ce7.s1(pdc.t0).X3;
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
            strArr = new String[]{sc6.M0(2131743260, null), sc6.M0(2131745086, null), sc6.M0(2131748469, null), sc6.M0(2131743259, null)};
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
            strArr = new String[]{sc6.M0(2131743259, null), sc6.M0(2131743260, null), sc6.M0(2131745086, null), sc6.M0(2131748469, null), sc6.M0(2131747540, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = ks2.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            r49 r49Var = new r49(activity, kqbVar);
            r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            r49Var.setTag(Integer.valueOf(i3));
            a(r49Var, pqb.g7, pqb.E5, kqbVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            r49Var.b(str3, z);
            m.addView(r49Var);
            r49Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ce7.s1(pdc.t0).X3.edit();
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
                        dr7.n(pdc.t0).f(j3, j2);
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
                            dr7.n(pdc.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            dr7.n(pdc.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = pdc.t0;
                            if (equals) {
                                dr7.n(i7).g(4);
                            } else {
                                dr7.n(i7).g(1);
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
        String M0 = sc6.M0(2131743261, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(sc6.M0(2131752562, null), null);
        return hdVar;
    }

    public static hd W(Context context, kqb kqbVar, String[] strArr, int i, String str, String str2, yt2 yt2Var) {
        kqb kqbVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    kqbVar2 = kqbVar;
                    z = true;
                    break;
                }
            }
        }
        kqbVar2 = kqbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar2, context);
        int i3 = pqb.L5;
        alertDialog$Builder.l(i, 72, pqb.w0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder T2 = gl.T2(str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = T2;
        if (z) {
            i2 = 2131747019;
        } else {
            i2 = 2131752882;
        }
        alertDialog$Builder.j(sc6.M0(i2, null), new zf(z, context, atomicBoolean, yt2Var, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131752877, null), new o(atomicBoolean, yt2Var, (byte) 6));
        hdVar.setOnDismissListener(new ff(atomicBoolean, yt2Var, (byte) 1));
        return hdVar;
    }

    public static void X(int i, long j, int i2, gfc gfcVar) {
        Y(i, j, i2, gfcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.gfc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.Y(int, long, int, gfc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, gfc gfcVar) {
        kqb g63Var;
        kqb kqbVar;
        if (arrayList.isEmpty()) {
            gfcVar.a(new HashMap());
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
            long M1 = ce7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = fg3.j(ce7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            wza.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && ce7.s1(i).Y3.getLong(km8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = gl.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.q0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        g63Var = S.getResourceProvider();
                        kqbVar = g63Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) gl.T2(sc6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', sc6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, sc6.M0(2131748300, null), spannableStringBuilder, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, kqbVar, gfcVar, v0, arrayList, hashMap), kqbVar, true);
                        return true;
                    }
                } else {
                    kqbVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) gl.T2(sc6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', sc6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, sc6.M0(2131748300, null), spannableStringBuilder2, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, kqbVar, gfcVar, v0, arrayList, hashMap), kqbVar, true);
                    return true;
                }
            }
            g63Var = new g63();
            kqbVar = g63Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) gl.T2(sc6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) gl.T2(sc6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', sc6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, sc6.M0(2131748300, null), spannableStringBuilder22, sc6.M0(2131748313, null), sc6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, kqbVar, gfcVar, v0, arrayList, hashMap), kqbVar, true);
            return true;
        }
        gfcVar.a(hashMap);
        return false;
    }

    public static void a(r49 r49Var, int i, int i2, kqb kqbVar) {
        for (int i3 = 0; i3 < r49Var.getChildCount(); i3++) {
            View childAt = r49Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                nrb.O((RadioButton) childAt, i, i2, kqbVar);
                return;
            }
        }
        r49Var.a(pqb.v0(i, kqbVar), pqb.v0(i2, kqbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = ce7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = fg3.j(ce7.s1(i).P2(j));
        }
        if (M1 > 0 && M1 > ce7.s1(i).Y3.getLong(km8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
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
        cs7Var3.setMaxValue(i7);
        cs7Var3.setMinValue(i4);
        int value = cs7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        cs7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        cs7Var2.setMinValue(i2);
        int value2 = cs7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        cs7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        cs7Var.setMinValue(i3);
    }

    public static void b0(hj hjVar, hd hdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            gl.u1(hjVar);
            String obj = hjVar.getText().toString();
            int i = pqb.a;
            oqb oqbVar = new oqb();
            File h = a.h();
            oqbVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            oqbVar.a = obj;
            pqb.g0 = pqb.Z0(pqb.I.j0);
            oqbVar.F = pdc.t0;
            pqb.v1(oqbVar, true, true, false);
            ep7.e().k(ep7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), oqbVar);
            hdVar.dismiss();
            SharedPreferences e1 = ce7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), sc6.M0(2131751667, null), 1).show();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public static long c(d51 d51Var, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3, cs7 cs7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((cs7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (cs7Var2.getValue() - 120) % 12);
        cs7Var.setMinValue(1);
        cs7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = cs7Var.getValue();
        int value3 = cs7Var3.getValue();
        int value4 = cs7Var4.getValue();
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
            d51Var.setText(sc6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.hd c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):hd");
    }

    public static void d(cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        cs7Var3.setMinValue(i3);
        int value = cs7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        cs7Var2.setMinValue(i);
        int value2 = cs7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        cs7Var.setMinValue(i2);
    }

    public static void d0(Context context, kqb kqbVar, String str, TLRPC.WebPage webPage, final gfc gfcVar, k62 k62Var) {
        final View view;
        Activity X = gl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final hd[] hdVarArr = new hd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String M0 = sc6.M0(2131746872, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131746873, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = pqb.j5;
        nrb.X(editTextBoldCursor, i, kqbVar);
        nrb.D(editTextBoldCursor, pqb.Oi, kqbVar);
        editTextBoldCursor.setHint(sc6.M0(2131746871, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.A(pqb.q6, kqbVar);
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
                mi miVar = mi.this;
                String trim = miVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = ij.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    gl.A3(miVar);
                    return true;
                }
                gfcVar.a(trim);
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.p1(0.06f, pqb.v0(i, kqbVar)));
        jrb K = nrb.K(0.06f, i);
        editTextBoldCursor.setBackground(b0);
        nrb.j(editTextBoldCursor, b0, K, null, kqbVar);
        LinearLayout j = ck9.j(context, 1);
        j.addView((View) editTextBoldCursor, que.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = v0d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            v0d v0dVar = new v0d(context, kqbVar);
            v0dVar.setWebPage(webPage);
            j.addView(v0dVar, que.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
        alertDialog$Builder.j(sc6.M0(2131751311, null), new o(editTextBoldCursor, gfcVar, (byte) 8));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new ag((byte) 7));
        if (k62Var != null) {
            alertDialog$Builder.h(sc6.M0(2131751555, null), new m0(k62Var, (byte) 14));
        }
        hdVarArr[0] = hdVar;
        hdVar.k0 = false;
        hdVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        hdVarArr[0].setOnShowListener(new hg(editTextBoldCursor, (byte) 0));
        hdVarArr[0].show();
        TextView textView = (TextView) hdVarArr[0].c(-3);
        if (textView != null) {
            nrb.X(textView, pqb.q7, null);
        }
    }

    public static void e(TextView textView, cs7 cs7Var, ki kiVar, li liVar) {
        String str;
        String str2;
        int value = cs7Var.getValue();
        int value2 = kiVar.getValue();
        int value3 = liVar.getValue();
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
            str = sc6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = sc6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = sc6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(sc6.a0(null, null, 2131746893, sc6.a0(null, null, 2131746892, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = sc6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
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
                    hdVar.U = sc6.M0(2131748504, null);
                    break;
                case 1:
                    hdVar.U = sc6.M0(2131746311, null);
                    break;
                case 2:
                    hdVar.U = sc6.M0(2131751705, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        hdVar.U = sc6.M0(2131752228, null);
                        break;
                    } else {
                        hdVar.U = sc6.M0(2131749135, null);
                        break;
                    }
                case 4:
                    hdVar.U = sc6.M0(2131743375, null);
                    break;
                case 5:
                    hdVar.U = sc6.M0(2131747849, null);
                    alertDialog$Builder.g(sc6.M0(2131748077, null), new h6(eVar, (byte) 2));
                    break;
                case 6:
                    if (z) {
                        hdVar.U = sc6.M0(2131752226, null);
                        break;
                    } else {
                        hdVar.U = sc6.M0(2131749133, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        hdVar.U = sc6.M0(2131754357, null);
                        break;
                    } else {
                        hdVar.U = sc6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    hdVar.U = sc6.M0(2131742465, null);
                    break;
                case '\n':
                    hdVar.U = sc6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        hdVar.U = sc6.M0(2131752229, null);
                        break;
                    } else {
                        hdVar.U = sc6.M0(2131749136, null);
                        break;
                    }
                case 14:
                    if (z) {
                        hdVar.U = sc6.M0(2131752227, null);
                        break;
                    } else {
                        hdVar.U = sc6.M0(2131749134, null);
                        break;
                    }
                case 15:
                    hdVar.S = sc6.M0(2131752240, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        hdVar.U = sc6.M0(2131752242, null);
                        break;
                    } else {
                        hdVar.U = sc6.M0(2131752241, null);
                        break;
                    }
                case 16:
                    hdVar.S = sc6.M0(2131752240, null);
                    hdVar.U = sc6.M0(2131743404, null);
                    break;
                case 17:
                    if (z) {
                        hdVar.U = sc6.M0(2131752225, null);
                        break;
                    } else {
                        hdVar.U = sc6.M0(2131749132, null);
                        break;
                    }
                case 18:
                    hdVar.U = sc6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        hdVar.U = sc6.M0(2131748857, null);
                        break;
                    } else if (z) {
                        hdVar.U = sc6.M0(2131748858, null);
                        break;
                    } else {
                        hdVar.U = sc6.M0(2131748855, null);
                        break;
                    }
                case 20:
                    hdVar.S = sc6.M0(2131742950, null);
                    hdVar.U = sc6.M0(2131743020, null);
                    break;
                default:
                    hdVar.U = sc6.M0(2131751062, null) + "\n" + tL_error.text;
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
                    user = ce7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                gl.e3(new s87(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static hd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, gfc gfcVar, kqb kqbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            gfcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        bh2[] bh2VarArr = new bh2[1];
        boolean[] zArr = {false};
        wb wbVar = new wb(activity, (byte) 10);
        ep7.i(wbVar);
        nrb.X(wbVar, pqb.j5, kqbVar);
        wbVar.setTextSize(1, 16.0f);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        wbVar.setGravity(i | 48);
        wbVar.setText(charSequence);
        rh rhVar = new rh(activity, bh2VarArr, (byte) 1);
        hd hdVar = alertDialog$Builder.a;
        hdVar.H = (byte) 6;
        alertDialog$Builder.n(rhVar);
        TextView textView = new TextView(activity);
        me4.w(textView, pqb.E8, kqbVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        rhVar.addView(textView, que.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (sc6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        rhVar.addView(wbVar, que.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            bh2 bh2Var = new bh2(1, kqbVar, activity);
            bh2VarArr[0] = bh2Var;
            int i7 = pqb.i6;
            hf0 f0 = pqb.f0(pqb.v0(i7, kqbVar), 7, gl.M(12.0f));
            jrb M2 = nrb.M(i7);
            bh2Var.setBackground(f0);
            nrb.j(bh2Var, f0, null, M2, kqbVar);
            bh2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (sc6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            bh2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            bh2VarArr[0].e(charSequence2, "", false, false, false);
            bh2 bh2Var2 = bh2VarArr[0];
            if (sc6.a0) {
                i6 = gl.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = gl.M(12.0f);
            if (sc6.a0) {
                M = 0;
            } else {
                M = gl.M(4.0f);
            }
            bh2Var2.setPadding(i6, M3, M, gl.M(12.0f));
            rhVar.addView(bh2VarArr[0], que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            bh2VarArr[0].setOnClickListener(new ce(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new de((byte) 0, gfcVar, zArr));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        if (z) {
            hdVar.Y0 = true;
        }
        hdVar.show();
        return hdVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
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
        int value = cs7Var.getValue();
        int value2 = cs7Var2.getValue();
        int value3 = cs7Var3.getValue();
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
        cs7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            cs7Var.setMaxValue(i3);
        }
        int value4 = cs7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        cs7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            cs7Var2.setMaxValue(i10);
        }
        int value5 = cs7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        cs7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            cs7Var3.setMaxValue(i9);
        }
        int value6 = cs7Var3.getValue();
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
            textView.setText(sc6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = sc6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = sc6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = sc6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = sc6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(sc6.a0("VoipChannelScheduleInfo", null, 2131743107, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(sc6.a0("VoipGroupScheduleInfo", null, 2131742986, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.lg7 r37, defpackage.kqb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, lg7, kqb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (fg3.y(j) && (M0 = ce7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !fd2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = ce7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = rg7.a0(i).F0(M0.id, fd2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, sc6.M0(2131745022, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(cv1 cv1Var, y57 y57Var, long j, kqb kqbVar, jm1 jm1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (cv1Var.getParentActivity() != null && y57Var != null) {
            k5 accountInstance = cv1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = ce7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = ce7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, cv1Var.getParentActivity());
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q0 = false;
                hdVar.O = new o1(jm1Var, (byte) 3);
                hdVar.S = sc6.M0(2131753677, null);
                if (user != null) {
                    hdVar.U = gl.T2(sc6.a0("BlockUserReplyAlert", null, 2131753671, cec.k(user, true)));
                } else {
                    hdVar.U = gl.T2(sc6.a0("BlockUserReplyAlert", null, 2131753671, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(cv1Var.getParentActivity());
                linearLayout.setOrientation(1);
                bh2[] bh2VarArr = {new bh2(1, kqbVar, cv1Var.getParentActivity())};
                bh2VarArr[0].setBackgroundDrawable(pqb.L0(false));
                bh2VarArr[0].setTag(0);
                bh2VarArr[0].e(sc6.M0(2131751459, null), "", true, false, false);
                bh2 bh2Var = bh2VarArr[0];
                if (sc6.a0) {
                    M = gl.M(16.0f);
                } else {
                    M = gl.M(8.0f);
                }
                if (sc6.a0) {
                    M2 = gl.M(8.0f);
                } else {
                    M2 = gl.M(16.0f);
                }
                bh2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(bh2VarArr[0], que.o(-1, -2));
                bh2VarArr[0].setOnClickListener(new ie(bh2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(sc6.M0(2131753680, null), new jh(user, accountInstance, cv1Var, chat, y57Var, bh2VarArr, kqbVar));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                cv1Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                }
            }
        }
    }

    public static hd i(Activity activity, ej ejVar) {
        if (pdc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        hd hdVar = alertDialog$Builder.a;
        tc tcVar = hdVar.M0;
        hd[] hdVarArr = new hd[1];
        LinearLayout m = ks2.m(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (pdc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = pdc.h(i).f();
                rb0 rb0Var = l5Var.e;
                rb0Var.q(f);
                l5Var.a.l(uv2.m(0, f.first_name, f.last_name), false);
                de0 de0Var = l5Var.c;
                de0Var.getImageReceiver().d = i;
                de0Var.g(f, rb0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                l5Var.setBackgroundDrawable(pqb.L0(false));
                m.addView(l5Var, que.o(-1, 50));
                l5Var.setOnClickListener(new c0(hdVarArr, tcVar, ejVar, (byte) 4));
            }
        }
        hdVar.S = sc6.M0(2131745391, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(sc6.M0(2131752562, null), null);
        hdVarArr[0] = hdVar;
        return hdVar;
    }

    public static void i0(Context context, int i, long j) {
        nx0 h = ck9.h(1, null, context, false);
        LinearLayout j2 = ck9.j(context, 1);
        j2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, que.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232792);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, que.e(-1, -1, 17));
        int M = gl.M(80.0f);
        int i2 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.w0(null, i2, false));
        jrb M2 = nrb.M(i2);
        frameLayout2.setBackground(K);
        nrb.j(frameLayout2, K, M2, null, null);
        frameLayout.addView(frameLayout2, que.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = pqb.G6;
        me4.w(textView, i3, null, 1, 20.0f);
        textView.setText(sc6.M0(2131752597, null));
        textView.setGravity(17);
        TextView m = km8.m(j2, textView, que.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        nrb.X(m, i3, null);
        m.setTextSize(1, 14.0f);
        ck9.r(null, null, 2131752598, new Object[]{fg3.k(i, j)}, m);
        m.setGravity(17);
        j2.addView(m, que.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        d51 d51Var = new d51(null, context, true);
        d51Var.i(sc6.M0(2131752599, null), false, true);
        j2.addView(d51Var, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.O = j2;
        d51Var.setOnClickListener(new ih(i, d51Var, h, j));
        h.J();
        h.show();
    }

    public static hd j(Context context, kqb kqbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String M0 = sc6.M0(2131754228, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        int i = pqb.L5;
        alertDialog$Builder.l(2131624118, 72, pqb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(sc6.M0(2131747019, null), new pg(context, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131751729, null), null);
        return hdVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = sc6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = sc6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = sc6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.a0("FloodWaitTime", null, 2131750638, G);
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
            eVar.showDialog(hdVar, true, null);
        }
    }

    public static void k(Context context, kqb kqbVar, gj gjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = pqb.j5;
        if (kqbVar != null) {
            w0 = kqbVar.f(i);
            w02 = kqbVar.f(pqb.h5);
            kqbVar.f(pqb.Aj);
            kqbVar.f(pqb.Ej);
            kqbVar.f(pqb.E8);
            kqbVar.f(pqb.G8);
            kqbVar.f(pqb.i6);
            w03 = kqbVar.f(pqb.Ji);
            w04 = kqbVar.f(pqb.Fi);
            w05 = kqbVar.f(pqb.Hi);
        } else {
            w0 = pqb.w0(null, i, false);
            w02 = pqb.w0(null, pqb.h5, false);
            pqb.w0(null, pqb.Aj, false);
            pqb.w0(null, pqb.Ej, false);
            pqb.w0(null, pqb.E8, false);
            pqb.w0(null, pqb.G8, false);
            pqb.w0(null, pqb.i6, false);
            w03 = pqb.w0(null, pqb.Ji, false);
            w04 = pqb.w0(null, pqb.Fi, false);
            w05 = pqb.w0(null, pqb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        int i4 = w02;
        int i5 = w03;
        wbd wbdVar = new wbd(context, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        pi piVar = new pi(context, kqbVar, iArr);
        piVar.setMinValue(0);
        piVar.setMaxValue(16);
        piVar.setTextColor(w0);
        piVar.setValue(0);
        piVar.setFormatter(new og(iArr, (byte) 0));
        qi qiVar = new qi(context, piVar, (byte) 0);
        qiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        qiVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131753862, null));
        textView.setTextColor(w0);
        ks2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        qiVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ri riVar = new ri(context, true, true, false, (byte) 0);
        linearLayout.addView(piVar, que.l(1.0f, 0, 270));
        riVar.setPadding(0, 0, 0, 0);
        riVar.setGravity(17);
        riVar.setTextColor(i5);
        riVar.setTextSize(gl.M(14.0f));
        riVar.setTypeface(gl.o());
        int M = gl.M(8.0f);
        riVar.setBackgroundDrawable(pqb.i0(M, M, M, M, i2, i3, i3));
        qiVar.addView(riVar, que.t(-1, 48, 83, 16, 15, 16, 16));
        riVar.setText(sc6.M0(2131751391, null));
        piVar.setOnValueChangedListener(new m0(riVar, (byte) 15));
        riVar.setOnClickListener(new bg(iArr, piVar, gjVar, wbdVar, (byte) 1));
        nx0 nx0Var = (nx0) wbdVar.b;
        nx0Var.O = qiVar;
        nx0Var.show();
        nx0Var.s0(i4);
        nx0Var.K(i4);
    }

    public static void k0(Context context, kqb kqbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = ce7.s1(i).b2(j);
        LinearLayout j2 = ck9.j(context, 1);
        j2.addView(new kwa(context, starGift, b2), que.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        nrb.X(textView, pqb.j5, kqbVar);
        textView.setTextSize(1, 16.0f);
        ck9.r(null, null, 2131749357, new Object[]{fg3.G(null, null, b2)}, textView);
        j2.addView(textView, que.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(sc6.M0(2131749358, null), new sd(runnable, (byte) 1));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public static wbd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, gfc gfcVar, Runnable runnable, boolean z, boolean z2, kqb kqbVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        wbd wbdVar = new wbd(context, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        cs7 cs7Var = new cs7(context, kqbVar);
        cs7Var.setTextOffset(gl.M(10.0f));
        cs7Var.setItemCount(5);
        cs7 cs7Var2 = new cs7(context, kqbVar);
        cs7Var2.setItemCount(5);
        cs7Var2.setTextOffset(-gl.M(10.0f));
        cs7 cs7Var3 = new cs7(context, kqbVar);
        cs7Var3.setItemCount(5);
        cs7Var3.setTextOffset(-gl.M(24.0f));
        hi hiVar = new hi(context, cs7Var, cs7Var2, cs7Var3);
        hiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        hiVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        me4.w(textView, pqb.j5, kqbVar, 1, 20.0f);
        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        hiVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        wd wdVar = new wd(cs7Var3, i7, cs7Var, cs7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(cs7Var, que.l(0.25f, 0, 270));
        cs7Var.setMinValue(1);
        cs7Var.setMaxValue(31);
        cs7Var.setWrapSelectorWheel(false);
        cs7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(wdVar, (byte) 9);
        cs7Var.setOnScrollListener(m0Var);
        cs7Var2.setMinValue(0);
        cs7Var2.setMaxValue(11);
        cs7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(cs7Var2, que.l(0.5f, 0, 270));
        cs7Var2.setFormatter(new e((byte) 17));
        cs7Var2.setOnScrollListener(m0Var);
        cs7Var3.setMinValue(i3);
        cs7Var3.setMaxValue(i7);
        cs7Var3.setWrapSelectorWheel(false);
        cs7Var3.setFormatter(new xd(i7, (byte) 0));
        linearLayout.addView(cs7Var3, que.l(0.25f, 0, 270));
        cs7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            cs7Var.setValue(tL_birthday.day);
            cs7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                cs7Var3.setValue(tL_birthday.year);
            } else {
                cs7Var3.setValue(i7);
            }
        } else {
            cs7Var.setValue(calendar.get(5));
            cs7Var2.setValue(calendar.get(2));
            cs7Var3.setValue(i7);
        }
        wdVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            s76 s76Var = new s76(context, null);
            s76Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
            s76Var.setTextSize(1, 13.0f);
            nrb.X(s76Var, pqb.q5, kqbVar);
            nrb.G(s76Var, pqb.Xc, kqbVar);
            s76Var.setGravity(17);
            frameLayout2.addView(s76Var, que.e(-2, -2, 17));
            hiVar.addView(frameLayout2, que.o(-1, -2));
            int i8 = pdc.t0;
            yd ydVar = new yd(i8, s76Var, (byte) 0);
            ydVar.run();
            ep7.f(i8).h(frameLayout2, ep7.k0, new cf2(ydVar, (byte) 3));
            uv2.r(i8).D(false);
        }
        if (z) {
            d51 d51Var = new d51(kqbVar, context, false);
            d51Var.i(sc6.M0(2131751627, null), false, true);
            d51Var.setOnClickListener(new zd(cs7Var3, i7, wdVar, (byte) 0));
            hiVar.addView(d51Var, que.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        textView2.setGravity(17);
        nrb.X(textView2, pqb.Ji, kqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(str2);
        int M = gl.M(24.0f);
        int i9 = pqb.Fi;
        int v0 = pqb.v0(i9, kqbVar);
        int i10 = pqb.Hi;
        int v02 = pqb.v0(i10, kqbVar);
        hf0 i0 = pqb.i0(M, M, M, M, v0, v02, v02);
        jrb M2 = nrb.M(i9);
        jrb M3 = nrb.M(i10);
        textView2.setBackground(i0);
        nrb.j(textView2, i0, M2, M3, kqbVar);
        g1f.b(textView2, 0.02f, 1.2f);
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
        hiVar.addView(textView2, que.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new ae(cs7Var, cs7Var2, cs7Var3, i7, wbdVar, gfcVar));
        if (z2) {
            d51 d51Var2 = new d51(kqbVar, context, false);
            d51Var2.i(sc6.M0(2131753700, null), false, true);
            d51Var2.f();
            d51Var2.setOnClickListener(new t(wbdVar, gfcVar, (byte) 12));
            hiVar.addView(d51Var2, que.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((nx0) wbdVar.b).O = hiVar;
        return wbdVar;
    }

    public static void l0(Context context, kqb kqbVar, String str, boolean z, final zec zecVar) {
        int i;
        if (!gl.D1(context)) {
            return;
        }
        final hd[] hdVarArr = new hd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String M0 = sc6.M0(2131747498, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = pqb.j5;
        nrb.X(textView, i2, kqbVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
        ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.p1(0.06f, pqb.v0(i2, kqbVar)));
        jrb K = nrb.K(0.06f, i2);
        textView.setBackground(b0);
        nrb.j(textView, b0, K, null, kqbVar);
        final bh2 bh2Var = new bh2(1, kqbVar, context);
        bh2Var.setMultiline(true);
        bh2Var.getTextView().getLayoutParams().width = -1;
        bh2Var.getTextView().setSingleLine(false);
        bh2Var.getTextView().setMaxLines(3);
        bh2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752850;
        } else {
            i = 2131752849;
        }
        bh2Var.e(sc6.M0(i, null), "", false, false, false);
        bh2Var.setOnClickListener(new pd(bh2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, que.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(bh2Var, que.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
        alertDialog$Builder.j(sc6.M0(2131747536, null), new ed() {
            @Override
            public final void w(hd hdVar2, int i3) {
                byte b = r4;
                hd[] hdVarArr2 = hdVarArr;
                bh2 bh2Var2 = bh2Var;
                zec zecVar2 = zecVar;
                switch (b) {
                    case 0:
                        zecVar2.a(Boolean.TRUE, Boolean.valueOf(bh2Var2.b()));
                        hd hdVar3 = hdVarArr2[0];
                        if (hdVar3 != null) {
                            hdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        zecVar2.a(Boolean.FALSE, Boolean.valueOf(bh2Var2.b()));
                        hd hdVar4 = hdVarArr2[0];
                        if (hdVar4 != null) {
                            hdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(sc6.M0(2131752562, null), new ed() {
            @Override
            public final void w(hd hdVar2, int i3) {
                byte b = r4;
                hd[] hdVarArr2 = hdVarArr;
                bh2 bh2Var2 = bh2Var;
                zec zecVar2 = zecVar;
                switch (b) {
                    case 0:
                        zecVar2.a(Boolean.TRUE, Boolean.valueOf(bh2Var2.b()));
                        hd hdVar3 = hdVarArr2[0];
                        if (hdVar3 != null) {
                            hdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        zecVar2.a(Boolean.FALSE, Boolean.valueOf(bh2Var2.b()));
                        hd hdVar4 = hdVarArr2[0];
                        if (hdVar4 != null) {
                            hdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        hdVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, m01 m01Var, TLRPC.WebPage webPage, kqb kqbVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!gl.D1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!n01.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = n01.d(str, z);
            af2 af2Var = new af2(context, str, j, z2, m01Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
            String M0 = sc6.M0(2131747498, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = pqb.j5;
            nrb.X(textView, i, kqbVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
            ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.p1(0.06f, pqb.v0(i, kqbVar)));
            jrb K = nrb.K(0.06f, i);
            textView.setBackground(b0);
            nrb.j(textView, b0, K, null, kqbVar);
            LinearLayout j2 = ck9.j(context, 1);
            j2.addView(textView, que.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = v0d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                v0d v0dVar = new v0d(context, kqbVar);
                v0dVar.setWebPage(webPage);
                j2.addView(v0dVar, que.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
            alertDialog$Builder.j(sc6.M0(2131747536, null), new m0(af2Var, (byte) 16));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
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
        s76 s76Var = new s76(context, null);
        ep7.i(s76Var);
        nrb.X(s76Var, pqb.j5, null);
        nrb.G(s76Var, pqb.Xc, null);
        s76Var.setTextSize(1, 16.0f);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        s76Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.s(gl.M(18.0f));
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(gl.M(20.0f));
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(de0Var, que.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        nrb.W(qoaVar, pqb.E8, null);
        qoaVar.setTextSize(20);
        qoaVar.setTypeface(gl.o());
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        qoaVar.setGravity(i3 | 16);
        qoaVar.setEllipsizeByGradient(true);
        qoaVar.l(user.first_name, false);
        if (user.scam) {
            qoaVar.i(pqb.f1);
        } else if (user.fake) {
            qoaVar.i(pqb.g1);
        } else if (user.verified) {
            Drawable e = b00.e(context, 2131232818);
            int i11 = pqb.z9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.x(qoaVar, e, i11, null, mode);
            Drawable e2 = b00.e(context, 2131232819);
            nrb.x(qoaVar, e2, pqb.A9, null, mode);
            qoaVar.i(new in2(e, e2));
        }
        TextView textView = new TextView(context);
        nrb.X(textView, pqb.m5, null);
        km8.w(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (sc6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new rd(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(sc6.M0(2131748081, null).concat("  "));
        fn2 fn2Var = new fn2(2131230878, 0);
        fn2Var.n = 1;
        fn2Var.c(gl.M(10.0f));
        valueOf.setSpan(fn2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = sc6.a0;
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
        frameLayout.addView(qoaVar, que.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = sc6.a0;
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
        frameLayout.addView(textView, que.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (sc6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(s76Var, que.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (cec.B(user)) {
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
        alertDialog$Builder.j(sc6.M0(2131744564, r5), new sd(runnable, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131752562, r5), r5);
        eVar.showDialog(hdVar, false, new td(runnable2, (byte) 0));
        s76Var.setText(gl.O2(sc6.M0(2131752869, r5), -1, 0, new ud(hdVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static wbd o(Activity activity, lg7 lg7Var, kqb kqbVar) {
        if (activity == null) {
            return null;
        }
        wbd wbdVar = new wbd(activity, kqbVar);
        ((nx0) wbdVar.b).w0 = false;
        cs7 cs7Var = new cs7(activity, kqbVar);
        cs7Var.setTextOffset(gl.M(10.0f));
        cs7Var.setItemCount(5);
        cs7 cs7Var2 = new cs7(activity, kqbVar);
        cs7Var2.setItemCount(5);
        cs7Var2.setTextOffset(-gl.M(10.0f));
        cs7 cs7Var3 = new cs7(activity, kqbVar);
        cs7Var3.setItemCount(5);
        cs7Var3.setTextOffset(-gl.M(24.0f));
        zh zhVar = new zh(activity, cs7Var, cs7Var2, cs7Var3, (byte) 6);
        zhVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        zhVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(sc6.M0(2131752089, null));
        me4.w(textView, pqb.j5, kqbVar, 1, 20.0f);
        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zhVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        wb wbVar = new wb(activity, (byte) 7);
        linearLayout.addView(cs7Var, que.l(0.25f, 0, 270));
        cs7Var.setMinValue(1);
        cs7Var.setMaxValue(31);
        cs7Var.setWrapSelectorWheel(false);
        cs7Var.setFormatter(new ag((byte) 11));
        qf qfVar = new qf(cs7Var, cs7Var2, cs7Var3, (byte) 2);
        cs7Var.setOnValueChangedListener(qfVar);
        cs7Var2.setMinValue(0);
        cs7Var2.setMaxValue(11);
        cs7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(cs7Var2, que.l(0.5f, 0, 270));
        cs7Var2.setFormatter(new ag((byte) 12));
        cs7Var2.setOnValueChangedListener(qfVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        cs7Var3.setMinValue(i);
        cs7Var3.setMaxValue(i2);
        cs7Var3.setWrapSelectorWheel(false);
        cs7Var3.setFormatter(new ag((byte) 13));
        linearLayout.addView(cs7Var3, que.l(0.25f, 0, 270));
        cs7Var3.setOnValueChangedListener(qfVar);
        cs7Var.setValue(31);
        cs7Var2.setValue(12);
        cs7Var3.setValue(i2);
        b(cs7Var, cs7Var2, cs7Var3);
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        nrb.X(wbVar, pqb.Ji, kqbVar);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        wbVar.setText(sc6.M0(2131748811, null));
        int M = gl.M(8.0f);
        int i3 = pqb.Fi;
        int v0 = pqb.v0(i3, kqbVar);
        int i4 = pqb.Hi;
        int v02 = pqb.v0(i4, kqbVar);
        hf0 i0 = pqb.i0(M, M, M, M, v0, v02, v02);
        jrb M2 = nrb.M(i3);
        jrb M3 = nrb.M(i4);
        wbVar.setBackground(i0);
        nrb.j(wbVar, i0, M2, M3, kqbVar);
        zhVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
        wbVar.setOnClickListener(new wf(cs7Var, cs7Var2, cs7Var3, calendar, lg7Var, wbdVar, (byte) 2));
        ((nx0) wbdVar.b).O = zhVar;
        return wbdVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, m01 m01Var, TLRPC.WebPage webPage, kqb kqbVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof cv1) {
                j = ((cv1) eVar).x8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, m01Var, webPage, kqbVar);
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
        if (eVar.getParentActivity() != null && user != null && !cec.z(user) && pdc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = sc6.M0(2131743256, null);
                a0 = sc6.a0("VideoCallAlert", null, 2131743257, cec.r(user));
            } else {
                M0 = sc6.M0(2131752604, null);
                a0 = sc6.a0("CallAlert", null, 2131752605, cec.r(user));
            }
            TextView textView = new TextView(parentActivity);
            ep7.i(textView);
            nrb.X(textView, pqb.j5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (sc6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(gl.T2(a0));
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.s(gl.M(12.0f));
            rb0Var.p = 1.0f;
            eVar.getCurrentAccount();
            rb0Var.q(user);
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(gl.M(20.0f));
            de0Var.g(user, rb0Var);
            if (sc6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(de0Var, que.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            me4.w(textView2, pqb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (sc6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = sc6.a0;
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
            frameLayout.addView(textView2, que.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (sc6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, que.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(sc6.M0(2131752607, null), new ah(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, kqb kqbVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = ce7.s1(i).g3;
        if ((i2 & 1) != 0) {
            b00.s(null, 2131748432, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            b00.s(null, 2131748434, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            b00.s(null, 2131748430, arrayList, 3, arrayList2);
        }
        arrayList.add(sc6.M0(2131748433, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        alertDialog$Builder.a.S = sc6.M0(2131748431, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            r49 r49Var = new r49(activity, kqbVar);
            r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            r49Var.setTag(Integer.valueOf(i3));
            a(r49Var, pqb.g7, pqb.E5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (kha.l0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            r49Var.b(charSequence, z2);
            int i4 = pqb.i6;
            hf0 f0 = pqb.f0(pqb.w0(null, i4, false), 2, -1);
            jrb M = nrb.M(i4);
            r49Var.setBackground(f0);
            nrb.j(r49Var, f0, null, M, null);
            linearLayout.addView(r49Var);
            r49Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        }
        hd o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.jg7 r37, defpackage.kqb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, jg7, kqb):void");
    }

    public static void q0(int i, kqb kqbVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, eVar.getParentActivity());
            String M0 = sc6.M0(2131743563, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (i == 1) {
                hdVar.U = sc6.M0(2131751044, null);
            } else if (i == 2) {
                hdVar.U = sc6.M0(2131751056, null);
            } else if (i == 3) {
                hdVar.U = sc6.M0(2131751050, null);
            } else if (i == 4) {
                hdVar.U = sc6.M0(2131751043, null);
            } else if (i == 5) {
                hdVar.U = sc6.M0(2131751055, null);
            } else if (i == 6) {
                hdVar.U = sc6.M0(2131751049, null);
            } else if (i == 7) {
                hdVar.U = sc6.M0(2131751047, null);
            } else if (i == 8) {
                hdVar.U = sc6.M0(2131751048, null);
            } else if (i == 9) {
                hdVar.U = sc6.M0(2131751039, null);
            } else if (i == 10) {
                hdVar.U = sc6.M0(2131751051, null);
            } else if (i == 11) {
                hdVar.U = sc6.M0(2131751040, null);
            } else if (i == 12) {
                hdVar.U = sc6.M0(2131751052, null);
            } else if (i == 13) {
                hdVar.U = sc6.M0(2131751037, null);
            } else if (i == 14) {
                hdVar.U = sc6.M0(2131751038, null);
            } else if (i == 15) {
                hdVar.U = sc6.M0(2131751045, null);
            } else if (i == 16) {
                hdVar.U = sc6.M0(2131751046, null);
            } else if (i == 17) {
                hdVar.U = sc6.M0(2131751057, null);
            } else if (i == 18) {
                hdVar.U = sc6.M0(2131751058, null);
            } else if (i == 19) {
                hdVar.U = sc6.M0(2131751053, null);
            } else if (i == 20) {
                hdVar.U = sc6.M0(2131751054, null);
            } else if (i == 21) {
                hdVar.U = sc6.M0(2131751041, null);
            } else if (i == 22) {
                hdVar.U = sc6.M0(2131751042, null);
            }
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
            eVar.showDialog(hdVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, jg7 jg7Var) {
        kqb kqbVar;
        if (eVar != null) {
            kqbVar = eVar.getResourceProvider();
        } else {
            kqbVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, jg7Var, kqbVar);
    }

    public static hd r0(e eVar, String str, String str2, kqb kqbVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            hd hdVar = L(eVar.getParentActivity(), str, str2, null, null, kqbVar).a;
            eVar.showDialog(hdVar);
            return hdVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.jg7 r53, final defpackage.kqb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, jg7, kqb):void");
    }

    public static hd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        hd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.c(-1)) != null) {
            nrb.X(textView, pqb.q7, null);
        }
        return M;
    }

    public static hd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, kqb kqbVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = ce7.s1(pdc.t0).X3;
        final String p = dr7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = uv6.g("color_", p, sharedPreferences, -16776961);
            } else if (fg3.y(j)) {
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
        LinearLayout m = ks2.m(activity, 1);
        String[] strArr = {sc6.M0(2131751969, null), sc6.M0(2131751974, null), sc6.M0(2131751963, null), sc6.M0(2131751975, null), sc6.M0(2131751976, null), sc6.M0(2131751977, null), sc6.M0(2131751965, null), sc6.M0(2131751970, null), sc6.M0(2131751964, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            r49 r49Var = new r49(activity, kqbVar);
            r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            r49Var.setTag(Integer.valueOf(i4));
            int i5 = nnb.e[i4];
            r49Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == nnb.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            r49Var.b(str, z);
            m.addView(r49Var);
            r49Var.setOnClickListener(new mf(m, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        String M0 = sc6.M0(2131748735, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(sc6.M0(2131745270, null), new ed() {
            @Override
            public final void w(hd hdVar2, int i6) {
                SharedPreferences.Editor edit = ce7.s1(pdc.t0).X3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(b00.i("color_", p), iArr2[0]);
                    dr7.n(pdc.t0).f(j3, j2);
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
                    dr7.n(pdc.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(sc6.M0(2131748734, null), new kf(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(sc6.M0(2131751557, null), new o(p, runnable, (byte) 5));
        }
        return hdVar;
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
        String M0 = sc6.M0(2131751745, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.a0("ContactNotRegistered", null, 2131751746, uv2.m(0, str, str2));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131748920, null), new ye((byte) 0, str3, eVar));
        eVar.showDialog(hdVar);
    }

    public static hd u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = sc6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = str;
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        if (z) {
            alertDialog$Builder.g(sc6.M0(2131743468, null), new pg(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final lg7 lg7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = pqb.L5;
        alertDialog$Builder.l(2131624120, 72, pqb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = gl.T2(sc6.M0(2131751731, null));
        alertDialog$Builder.j(sc6.M0(2131751730, null), new ed() {
            @Override
            public final void w(hd hdVar, int i2) {
                byte b = r2;
                lg7 lg7Var2 = lg7Var;
                switch (b) {
                    case 0:
                        lg7Var2.a(1);
                        return;
                    default:
                        lg7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(sc6.M0(2131751729, null), new ed() {
            @Override
            public final void w(hd hdVar, int i2) {
                byte b = r2;
                lg7 lg7Var2 = lg7Var;
                switch (b) {
                    case 0:
                        lg7Var2.a(1);
                        return;
                    default:
                        lg7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, cs7Var2.getValue());
        calendar.set(1, cs7Var3.getValue());
        cs7Var.setMinValue(1);
        cs7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, af afVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final cs7 cs7Var = new cs7(context, null);
        final cs7 cs7Var2 = new cs7(context, null);
        final cs7 cs7Var3 = new cs7(context, null);
        linearLayout.addView(cs7Var2, que.l(0.3f, 0, -2));
        cs7Var2.setOnScrollListener(new zr7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                cs7 cs7Var4 = cs7Var3;
                cs7 cs7Var5 = cs7Var;
                cs7 cs7Var6 = cs7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            ij.d(cs7Var6, cs7Var5, cs7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            ij.d(cs7Var6, cs7Var5, cs7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            ij.d(cs7Var6, cs7Var5, cs7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        cs7Var.setMinValue(0);
        cs7Var.setMaxValue(11);
        linearLayout.addView(cs7Var, que.l(0.3f, 0, -2));
        cs7Var.setFormatter(new e((byte) 22));
        cs7Var.setOnValueChangedListener(new qf(cs7Var2, cs7Var, cs7Var3, (byte) 0));
        cs7Var.setOnScrollListener(new zr7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                cs7 cs7Var4 = cs7Var3;
                cs7 cs7Var5 = cs7Var;
                cs7 cs7Var6 = cs7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            ij.d(cs7Var6, cs7Var5, cs7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            ij.d(cs7Var6, cs7Var5, cs7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            ij.d(cs7Var6, cs7Var5, cs7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        cs7Var3.setMinValue(i + i7);
        cs7Var3.setMaxValue(i2 + i7);
        cs7Var3.setValue(i7 + i3);
        linearLayout.addView(cs7Var3, que.l(0.4f, 0, -2));
        cs7Var3.setOnValueChangedListener(new qf(cs7Var2, cs7Var, cs7Var3, (byte) 1));
        cs7Var3.setOnScrollListener(new zr7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                cs7 cs7Var4 = cs7Var3;
                cs7 cs7Var5 = cs7Var;
                cs7 cs7Var6 = cs7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            ij.d(cs7Var6, cs7Var5, cs7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            ij.d(cs7Var6, cs7Var5, cs7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            ij.d(cs7Var6, cs7Var5, cs7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(cs7Var2, cs7Var, cs7Var3);
        if (z) {
            d(cs7Var2, cs7Var, cs7Var3);
        }
        if (i4 != -1) {
            cs7Var2.setValue(i4);
            cs7Var.setValue(i5);
            cs7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(sc6.M0(2131745270, null), new rf(z, cs7Var2, cs7Var, cs7Var3, afVar));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, gj gjVar) {
        if (context == null) {
            return;
        }
        int w0 = pqb.w0(null, pqb.j5, false);
        int w02 = pqb.w0(null, pqb.h5, false);
        pqb.w0(null, pqb.Aj, false);
        pqb.w0(null, pqb.Ej, false);
        pqb.w0(null, pqb.E8, false);
        pqb.w0(null, pqb.G8, false);
        pqb.w0(null, pqb.i6, false);
        int w03 = pqb.w0(null, pqb.Ji, false);
        int w04 = pqb.w0(null, pqb.Fi, false);
        int w05 = pqb.w0(null, pqb.Hi, false);
        wbd wbdVar = new wbd(context, (kqb) null);
        ((nx0) wbdVar.b).w0 = false;
        cs7 cs7Var = new cs7(context, null);
        cs7Var.setTextColor(w0);
        cs7Var.setTextOffset(gl.M(10.0f));
        cs7Var.setItemCount(5);
        cs7 cs7Var2 = new cs7(context, null);
        cs7Var2.setItemCount(5);
        cs7Var2.setTextColor(w0);
        cs7Var2.setTextOffset(-gl.M(10.0f));
        cs7 cs7Var3 = new cs7(context, null);
        cs7Var3.setItemCount(5);
        cs7Var3.setTextColor(w0);
        cs7Var3.setTextOffset(-gl.M(34.0f));
        cs7 cs7Var4 = cs7Var;
        zh zhVar = new zh(context, cs7Var4, cs7Var2, cs7Var3, (byte) 2);
        zhVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        zhVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zhVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        wb wbVar = new wb(context, (byte) 2);
        linearLayout.addView(cs7Var4, que.l(0.5f, 0, 270));
        cs7Var4.setMinValue(0);
        cs7Var4.setMaxValue(365);
        cs7Var4.setWrapSelectorWheel(false);
        cs7Var4.setFormatter(new e((byte) 25));
        he heVar = new he(cs7Var4, cs7Var2, cs7Var3, (byte) 1);
        cs7Var4.setOnValueChangedListener(heVar);
        cs7Var2.setMinValue(0);
        cs7Var2.setMaxValue(23);
        linearLayout.addView(cs7Var2, que.l(0.2f, 0, 270));
        cs7Var2.setFormatter(new e((byte) 26));
        cs7Var2.setOnValueChangedListener(heVar);
        cs7Var3.setMinValue(0);
        cs7Var3.setMaxValue(59);
        cs7Var3.setValue(0);
        cs7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(cs7Var3, que.l(0.3f, 0, 270));
        cs7Var3.setOnValueChangedListener(heVar);
        if (j > 0 && j != 2147483646) {
            long j2 = j * 1000;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                cs7Var3.setValue(calendar.get(12));
                cs7Var2.setValue(calendar.get(11));
                cs7Var4 = cs7Var4;
                cs7Var4.setValue(timeInMillis);
            } else {
                cs7Var4 = cs7Var4;
            }
        }
        g(null, null, 0L, 0L, 0, cs7Var4, cs7Var2, cs7Var3);
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int M = gl.M(8.0f);
        wbVar.setBackgroundDrawable(pqb.i0(M, M, M, M, w04, w05, w05));
        wbVar.setText(str2);
        zhVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
        wbVar.setOnClickListener(new wf(cs7Var4, cs7Var2, cs7Var3, calendar, gjVar, wbdVar, (byte) 0));
        nx0 nx0Var = (nx0) wbdVar.b;
        nx0Var.O = zhVar;
        nx0Var.show();
        nx0Var.s0(w02);
        nx0Var.K(w02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.y57 r51, final android.util.SparseArray[] r52, final defpackage.t57 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.jm1 r58, final defpackage.kqb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, y57, android.util.SparseArray[], t57, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, jm1, kqb):void");
    }

    public static hd z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = sc6.M0(2131748463, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131748464, null);
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131748466, null), new od(launchActivity, (byte) 2));
        return hdVar;
    }
}
