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
public abstract class dk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static de A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder V2 = bm.V2(ii6.M0(2131746946, null));
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        int i = eyb.F5;
        alertDialog$Builder.l(2131624123, 72, eyb.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(ii6.M0(2131746942, null), new jf(activity, (byte) 0));
        alertDialog$Builder.g(ii6.M0(2131751731, null), null);
        return deVar;
    }

    public static de B(Activity activity, boolean z, TLRPC.User user, tl7 tl7Var, ayb aybVar) {
        int i;
        int i2;
        int v0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {ii6.M0(2131745251, null), ii6.M0(2131745250, null), ii6.M0(2131745249, null), ii6.M0(2131745248, null)};
        LinearLayout k = zu2.k(activity, 1);
        k.setPadding(0, 0, 0, bm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(ii6.M0(2131748562, null));
        } else if (user != null) {
            textView.setText(ii6.a0(null, null, 2131748559, tlc.k(user, true)));
        } else {
            textView.setText(ii6.M0(2131748560, null));
        }
        gzb.X(textView, eyb.d5, aybVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (ii6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        k.addView(textView, j3f.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            mb9 mb9Var = new mb9(activity, aybVar);
            mb9Var.d = (byte) 42;
            mb9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            mb9Var.setTag(Integer.valueOf(i5));
            a(mb9Var, eyb.a7, eyb.y5, aybVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            mb9Var.b(str, z2);
            k.addView(mb9Var);
            mb9Var.setOnClickListener(new hg(iArr, k));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, activity);
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = ii6.M0(2131748561, null);
        } else {
            int i6 = eyb.F5;
            if (aybVar != null) {
                v0 = aybVar.f(i6);
            } else {
                v0 = eyb.v0(null, i6, false);
            }
            deVar.c0 = new yna(activity, 0);
            deVar.d0 = v0;
            deVar.e0 = -1;
            if (aybVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(ii6.M0(2131745093, null), new o(iArr, tl7Var, (byte) 7));
        alertDialog$Builder.h(ii6.M0(2131752564, null), null);
        return deVar;
    }

    public static vy0 C(final long j, final long j2, final ayb aybVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        vy0 i = dt8.i(eVar.getParentActivity(), false, 1, aybVar);
        i.O = ii6.M0(2131747566, null);
        i.P = true;
        CharSequence[] charSequenceArr = {ii6.a0("MuteFor", null, 2131748023, ii6.G(1, "Hours", new Object[0])), ii6.a0("MuteFor", null, 2131748023, ii6.G(8, "Hours", new Object[0])), ii6.a0("MuteFor", null, 2131748023, ii6.G(2, "Days", new Object[0])), ii6.M0(2131748024, null)};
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
                qx7.n(glc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (m41.a(eVar2)) {
                    m41.z(eVar2, i3, 0, aybVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, ayb aybVar, bk bkVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = eyb.d5;
        if (aybVar != null) {
            v0 = aybVar.f(i);
            v02 = aybVar.f(eyb.b5);
            aybVar.f(eyb.sj);
            aybVar.f(eyb.wj);
            aybVar.f(eyb.y8);
            aybVar.f(eyb.A8);
            aybVar.f(eyb.c6);
            v03 = aybVar.f(eyb.Bi);
            v04 = aybVar.f(eyb.xi);
            v05 = aybVar.f(eyb.zi);
        } else {
            v0 = eyb.v0(null, i, false);
            v02 = eyb.v0(null, eyb.b5, false);
            eyb.v0(null, eyb.sj, false);
            eyb.v0(null, eyb.wj, false);
            eyb.v0(null, eyb.y8, false);
            eyb.v0(null, eyb.A8, false);
            eyb.v0(null, eyb.c6, false);
            v03 = eyb.v0(null, eyb.Bi, false);
            v04 = eyb.v0(null, eyb.xi, false);
            v05 = eyb.v0(null, eyb.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        ckd ckdVar = new ckd(context, aybVar);
        Object obj = ckdVar.a;
        ((vy0) obj).u0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        qj qjVar = new qj(context, aybVar, iArr);
        qjVar.setMinValue(0);
        qjVar.setMaxValue(20);
        qjVar.setTextColor(v0);
        qjVar.setValue(0);
        qjVar.setFormatter(new jh(iArr, (byte) 1));
        lj ljVar = new lj(context, qjVar, (byte) 1);
        ljVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ljVar.addView(frameLayout, j3f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131748021, null));
        textView.setTextColor(v0);
        zu2.r(textView, 1, 20.0f);
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ljVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(qjVar, j3f.l(1.0f, 0, 270));
        qjVar.setOnValueChangedListener(new vg((byte) 18));
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int M = bm.M(8.0f);
        acVar.setBackgroundDrawable(eyb.g0(M, M, M, M, i2, i3, i3));
        acVar.setText(ii6.M0(2131753852, null));
        ljVar.addView(acVar, j3f.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new wg(iArr, qjVar, bkVar, ckdVar, (byte) 2));
        vy0 vy0Var = (vy0) obj;
        vy0Var.N = ljVar;
        vy0Var.show();
        vy0Var.o0(v02);
        vy0Var.H(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        HashMap hashMap = new HashMap();
        int i = eyb.F5;
        hashMap.put("info1", Integer.valueOf(eyb.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(eyb.v0(null, i, false)));
        alertDialog$Builder.l(2131624111, 52, eyb.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        deVar.X = true;
        alertDialog$Builder.j(ii6.M0(2131752000, null), null);
        deVar.U = str2;
        return alertDialog$Builder;
    }

    public static de F(Activity activity, long j, final long j2, int i, final Runnable runnable, ayb aybVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = mj7.s1(glc.t0).Z3;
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
            charSequenceArr = new String[]{ii6.M0(2131747522, null), ii6.M0(2131747524, null), ii6.M0(2131747523, null), ii6.M0(2131747525, null), ii6.M0(2131747521, null)};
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
                charSequenceArr2[0] = ii6.M0(2131747524, null);
                charSequenceArr2[1] = ii6.M0(2131747523, null);
                charSequenceArr2[c] = ii6.M0(2131747525, null);
                charSequenceArr2[3] = ii6.M0(2131747521, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = ii6.M0(2131747524, null);
            charSequenceArr22[1] = ii6.M0(2131747523, null);
            charSequenceArr22[c] = ii6.M0(2131747525, null);
            charSequenceArr22[3] = ii6.M0(2131747521, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout k = zu2.k(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, aybVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            mb9 mb9Var = new mb9(activity, aybVar);
            mb9Var.setPadding(bm.M(4.0f), i7, bm.M(4.0f), i7);
            mb9Var.setTag(Integer.valueOf(i8));
            a(mb9Var, eyb.a7, eyb.y5, aybVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            mb9Var.b(charSequence, z);
            k.addView(mb9Var);
            mb9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = mj7.s1(glc.t0).Z3.edit();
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
                        qx7.n(glc.t0).f(j4, j2);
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
                        qx7.n(glc.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = ii6.M0(2131747548, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(ii6.M0(2131752564, null), null);
        return deVar;
    }

    public static void G(int i, long j, s83 s83Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            hh hhVar = new hh(i, j, s83Var, context, photo);
            vy0 vy0Var = new vy0(1, (ayb) s83Var, context, true);
            vy0Var.G();
            vy0Var.O = ii6.M0(2131745852, null);
            vy0Var.P = true;
            ih ihVar = new ih(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, s83Var, hhVar, (byte) 0);
            vy0Var.L = new CharSequence[]{ii6.M0(2131745861, null), ii6.M0(2131745867, null), ii6.M0(2131745860, null), ii6.M0(2131745869, null), ii6.M0(2131745866, null), ii6.M0(2131745864, null), ii6.M0(2131745863, null), ii6.M0(2131745865, null)};
            vy0Var.M = new int[]{2131232105, 2131232345, 2131232348, 2131232078, 2131232344, 2131232347, 2131232349, 2131232346};
            vy0Var.K = ihVar;
            vy0Var.show();
        }
    }

    public static ckd H(final Context context, final long j, long j2, int i, boolean z, final bk bkVar, Runnable runnable, ak akVar, ayb aybVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        ui uiVar;
        ViewGroup viewGroup2;
        boolean[] zArr;
        t7 t7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        cg7 cg7Var;
        int[] iArr2;
        final xi xiVar;
        t7 t7Var2;
        int i2;
        View view;
        int i3;
        String[] strArr2;
        eb9 eb9Var;
        cg7 cg7Var2;
        ?? r4;
        int i4;
        final vy0 vy0Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = glc.h(glc.t0).e();
        final ckd ckdVar = new ckd(context, aybVar);
        Object obj2 = ckdVar.a;
        ((vy0) obj2).u0 = false;
        final py7 py7Var = new py7(context, aybVar);
        int i5 = akVar.a;
        int i6 = akVar.c;
        int i7 = akVar.b;
        py7Var.setTextColor(i5);
        py7Var.setTextOffset(bm.M(10.0f));
        py7Var.setItemCount(5);
        final ?? py7Var2 = new py7(context, aybVar);
        py7Var2.setWrapSelectorWheel(true);
        py7Var2.setAllItemsCount(24);
        py7Var2.setItemCount(5);
        py7Var2.setTextColor(i5);
        py7Var2.setTextOffset(-bm.M(10.0f));
        final ?? py7Var3 = new py7(context, aybVar);
        py7Var3.setWrapSelectorWheel(true);
        py7Var3.setAllItemsCount(60);
        py7Var3.setItemCount(5);
        py7Var3.setTextColor(i5);
        py7Var3.setTextOffset(-bm.M(34.0f));
        ViewGroup frameLayout2 = new FrameLayout(context);
        ui uiVar2 = new ui(context, py7Var, py7Var2, py7Var3, (byte) 1);
        uiVar2.setClipToPadding(false);
        uiVar2.setClipChildren(false);
        uiVar2.setOrientation(1);
        frameLayout2.addView(uiVar2, j3f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, j3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        uiVar2.addView(frameLayout4, j3f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(ii6.M0(2131745148, null));
        } else {
            r22 = 0;
            textView.setText(ii6.M0(2131745499, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        frameLayout4.addView(textView, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!si3.D(j) || j == e || (X1 = mj7.s1(glc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            uiVar = uiVar2;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = tlc.k(X1, true);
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
            uiVar = uiVar2;
            c = 2;
            zArr = zArr2;
            j3 = e;
            ViewGroup viewGroup3 = frameLayout4;
            t7Var = new t7(context, null, 0, akVar.a, false, aybVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231250);
            t7Var.setBackground(eyb.c0(i6, 1, -1));
            viewGroup3.addView(t7Var, j3f.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, ii6.a0(null, null, 2131745490, str));
            t7Var.setContentDescription(ii6.M0(2131754834, null));
            viewGroup2 = viewGroup3;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new t(t7Var, akVar, (byte) 13));
            t7Var.setDelegate(new cf(bkVar, zArr, ckdVar, (byte) 0));
        }
        ?? imageView = new ImageView(context2);
        eb9 eb9Var2 = new eb9(2131624112, bm.M(24.0f), bm.M(24.0f), true, null);
        eb9Var2.F(true);
        eb9Var2.h = true;
        eb9Var2.start();
        eb9Var2.I(40);
        eb9Var2.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(eb9Var2);
        imageView.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(eyb.c0(i6, 1, -1));
        viewGroup2.addView(imageView, j3f.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        uiVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(py7Var, j3f.l(0.5f, 0, 270));
        py7Var.setMinValue(0);
        py7Var.setMaxValue(365);
        py7Var.setWrapSelectorWheel(false);
        py7Var.setFormatter(new e((byte) 18));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        ny7 ny7Var = new ny7() {
            @Override
            public final void k(py7 py7Var4, int i8) {
                int i9;
                if (j4 == j) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                dk.g(ac.this, null, 0L, 0L, i9, py7Var, py7Var2, py7Var3);
            }
        };
        py7Var.setOnValueChangedListener(ny7Var);
        py7Var2.setMinValue(0);
        py7Var2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(py7Var2, j3f.l(0.2f, 0, 270));
        py7Var2.setFormatter(new e((byte) 20));
        py7Var2.setOnValueChangedListener(ny7Var);
        py7Var3.setMinValue(0);
        py7Var3.setMaxValue(59);
        py7Var3.setValue(0);
        py7Var3.setFormatter(new e((byte) 21));
        linearLayout.addView(py7Var3, j3f.l(0.3f, 0, 270));
        py7Var3.setOnValueChangedListener(ny7Var);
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
                py7Var3.setValue(calendar.get(12));
                py7Var2.setValue(calendar.get(11));
                py7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, py7Var, py7Var2, py7Var3);
        if (ConnectionsManager.getInstance(glc.t0).isTestBackend()) {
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
            strArr[0] = ii6.M0(2131748218, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = ii6.M0(2131748220, null);
            strArr[4] = ii6.M0(2131748217, null);
            strArr[5] = ii6.M0(2131748221, null);
            strArr[6] = ii6.M0(2131748219, null);
            strArr[7] = ii6.M0(2131748223, null);
            strArr[8] = ii6.M0(2131748222, null);
            strArr[9] = ii6.M0(2131748216, null);
            cg7Var = null;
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
            cg7Var = null;
            strArr[0] = ii6.M0(2131748218, null);
            strArr[1] = ii6.M0(2131748220, null);
            strArr[c2] = ii6.M0(2131748217, null);
            strArr[3] = ii6.M0(2131748221, null);
            strArr[4] = ii6.M0(2131748219, null);
            strArr[5] = ii6.M0(2131748223, null);
            strArr[6] = ii6.M0(2131748222, null);
            strArr[7] = ii6.M0(2131748216, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            xiVar = py7Var2;
            t7Var2 = t7Var3;
            i2 = i7;
            view = imageView;
            i3 = 0;
            strArr2 = strArr3;
            eb9Var = eb9Var2;
            cg7Var2 = cg7Var;
            r4 = cg7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = eyb.s(i2, eyb.p1(0.075f, i5));
            int[] iArr4 = iArr;
            int p1 = eyb.p1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            int M = bm.M(14.0f);
            int s2 = eyb.s(s, p1);
            textView2.setBackground(eyb.g0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            xiVar = py7Var2;
            i3 = 0;
            t7Var2 = t7Var3;
            view = imageView;
            eb9Var = eb9Var2;
            cg7Var2 = new cg7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            cg7Var2.run();
            frameLayout5.addView(textView2, j3f.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            uiVar.addView(frameLayout5, j3f.o(-1, -2));
            cg7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(bm.M(34.0f), i3, bm.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(akVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int i8 = akVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(wxb.e(i8, fArr));
        uiVar.addView(acVar, j3f.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i10;
                zArr4[0] = false;
                if (j4 == j) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                py7 py7Var4 = py7Var;
                xi xiVar2 = xiVar;
                yi yiVar = py7Var3;
                boolean g = dk.g(null, null, 0L, 0L, i10, py7Var4, xiVar2, yiVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, py7Var4.getValue());
                calendar4.set(11, xiVar2.getValue());
                calendar4.set(12, yiVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z3 = zArr3[0];
                bkVar.H((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z3);
                ((vy0) ckdVar.a).w0.run();
            }
        });
        vy0 vy0Var2 = (vy0) obj3;
        vy0Var2.N = viewGroup;
        vy0Var2.show();
        vy0Var2.setOnDismissListener(new qg(runnable, zArr4));
        vy0Var2.o0(i9);
        vy0Var2.H(i9);
        if (cg7Var != null) {
            i4 = 1;
            vy0Var = vy0Var2;
            cg7Var.setOnClickListener(new sh(frameLayout, aybVar, vy0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, cg7Var2));
        } else {
            i4 = 1;
            vy0Var = vy0Var2;
        }
        final vm5[] vm5VarArr = new vm5[i4];
        final t7 t7Var4 = t7Var2;
        final eb9 eb9Var3 = eb9Var;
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
                eb9 eb9Var4 = eb9Var3;
                int i15 = eb9Var4.b0;
                if (!z3) {
                    if (i15 >= 40) {
                        eb9Var4.I(0);
                    }
                    eb9Var4.L(40);
                    eb9Var4.start();
                } else {
                    if (i15 < 40) {
                        eb9Var4.I(40);
                    }
                    eb9Var4.L(80);
                    eb9Var4.start();
                }
                vm5[] vm5VarArr2 = vm5VarArr;
                vm5 vm5Var = vm5VarArr2[0];
                if (vm5Var != null) {
                    vm5Var.f(true);
                    vm5VarArr2[0] = null;
                }
                mj7 s1 = mj7.s1(glc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = mj7.s1(glc.t0).M0(Long.valueOf(-j6));
                vm5 vm5Var2 = new vm5(context, 3);
                vm5VarArr2[0] = vm5Var2;
                vm5Var2.s();
                vm5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                vm5Var2.r(20.0f);
                vm5Var2.t(bm.M(12.0f), bm.M(4.0f), eyb.p1(0.25f, -16777216));
                if (bf2.V(M02)) {
                    if (zArr5[0]) {
                        i14 = 2131745494;
                    } else {
                        i14 = 2131745498;
                    }
                    M0 = ii6.M0(i14, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr5[0]) {
                            i12 = 2131745491;
                        } else {
                            i12 = 2131745495;
                        }
                        M0 = ii6.M0(i12, null);
                    } else {
                        if (zArr5[0]) {
                            i11 = 2131745493;
                        } else {
                            i11 = 2131745497;
                        }
                        M0 = ii6.a0(null, null, i11, tlc.l(X12));
                    }
                } else {
                    if (zArr5[0]) {
                        i10 = 2131745492;
                    } else {
                        i10 = 2131745496;
                    }
                    M0 = ii6.M0(i10, null);
                }
                vm5Var2.u(M0);
                vm5Var2.d = 5000L;
                if (t7Var4 != null) {
                    i13 = 42;
                } else {
                    i13 = -8;
                }
                vm5Var2.o(1.0f, -(i13 + 20));
                vm5Var2.r0 = new oh(vm5Var2, (byte) 0);
                vy0 vy0Var3 = vy0Var;
                vy0Var3.b.setClipToPadding(false);
                vy0Var3.b.setClipChildren(false);
                vy0Var3.b.addView(vm5Var2, j3f.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                vm5Var2.w();
            }
        });
        return ckdVar;
    }

    public static ckd I(Context context, long j, bk bkVar, ayb aybVar) {
        return H(context, j, -1L, 0, false, bkVar, null, new ak(aybVar), aybVar);
    }

    public static void J(Context context, long j, bk bkVar) {
        H(context, j, -1L, 0, false, bkVar, null, new ak(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, ayb aybVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        if (str == null) {
            str = ii6.M0(2131689472, null);
        }
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(ii6.M0(2131747473, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        alertDialog$Builder.j(str3, new oe(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static de M(Context context, ayb aybVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = charSequence;
        alertDialog$Builder.j(str2, new oe(runnable, (byte) 4));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        return deVar;
    }

    public static o8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view != null) {
            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            o8Var.setClippingEnabled(true);
            o8Var.setAnimationStyle(2131755192);
            o8Var.setFocusable(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
            o8Var.setInputMethodMode(2);
            o8Var.getContentView().setFocusableInTouchMode(true);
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
            o8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
            o8Var.b();
            return o8Var;
        }
        return null;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, ayb aybVar, yl7 yl7Var) {
        View view;
        ayb a1 = eyb.a1(aybVar);
        Activity X = bm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        de[] deVarArr = new de[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1, context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = eyb.d5;
        gzb.X(editTextBoldCursor, i2, a1);
        gzb.D(editTextBoldCursor, eyb.Gi, a1);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(11.0f), bm.M(16.0f), bm.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(eyb.k6, a1);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new vf(editTextBoldCursor, i, yl7Var, deVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new aj(i, editTextBoldCursor));
        ShapeDrawable Y = eyb.Y(bm.M(22.0f), eyb.p1(0.06f, eyb.u0(i2, a1)));
        czb K = gzb.K(0.06f, i2);
        editTextBoldCursor.setBackground(Y);
        gzb.j(editTextBoldCursor, Y, K, null, a1);
        LinearLayout i3 = qs9.i(context, 1);
        i3.addView((View) editTextBoldCursor, j3f.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(i3);
        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new wf((Object) editTextBoldCursor, i, yl7Var, (byte) 0));
        alertDialog$Builder.g(ii6.M0(2131752564, null), new e((byte) 19));
        deVarArr[0] = deVar;
        if (eVar != null) {
            bm.X2(X, eVar.getClassGuid());
        }
        de deVar2 = deVarArr[0];
        deVar2.k0 = false;
        deVar2.setOnDismissListener(new xf(editTextBoldCursor, eVar, X, (byte) 0));
        deVarArr[0].setOnShowListener(new yf(editTextBoldCursor, (byte) 0));
        deVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, ayb aybVar, yl7 yl7Var) {
        O(context, eVar, ii6.M0(2131744359, null), ii6.M0(2131744366, null), ii6.M0(2131744340, null), null, 12, ii6.M0(2131751712, null), aybVar, yl7Var);
    }

    public static ckd Q(Context context, long j, final bk bkVar, ayb aybVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int v0 = eyb.v0(null, eyb.d5, false);
        int v02 = eyb.v0(null, eyb.b5, false);
        eyb.v0(null, eyb.sj, false);
        eyb.v0(null, eyb.wj, false);
        eyb.v0(null, eyb.y8, false);
        eyb.v0(null, eyb.A8, false);
        int i7 = eyb.c6;
        eyb.v0(null, i7, false);
        int v03 = eyb.v0(null, eyb.Bi, false);
        int v04 = eyb.v0(null, eyb.xi, false);
        eyb.v0(null, eyb.zi, false);
        if (context == null) {
            return null;
        }
        final ckd ckdVar = new ckd(context, aybVar);
        Object obj = ckdVar.a;
        ((vy0) obj).u0 = false;
        final py7 py7Var = new py7(context, aybVar);
        py7Var.setTextColor(v0);
        py7Var.setTextOffset(bm.M(10.0f));
        py7Var.setItemCount(5);
        final ?? py7Var2 = new py7(context, aybVar);
        py7Var2.setWrapSelectorWheel(true);
        py7Var2.setAllItemsCount(24);
        py7Var2.setItemCount(5);
        py7Var2.setTextColor(v0);
        py7Var2.setTextOffset(-bm.M(10.0f));
        final ?? py7Var3 = new py7(context, aybVar);
        py7Var3.setWrapSelectorWheel(true);
        py7Var3.setAllItemsCount(60);
        py7Var3.setItemCount(5);
        py7Var3.setTextColor(v0);
        py7Var3.setTextOffset(-bm.M(34.0f));
        ui uiVar = new ui(context, py7Var, py7Var2, py7Var3, (byte) 7);
        uiVar.setOrientation(1);
        LinearLayout i8 = qs9.i(context, 1);
        uiVar.addView(i8, j3f.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743930;
        } else {
            i2 = 2131746737;
        }
        textView.setText(ii6.M0(i2, null));
        textView.setTextColor(v0);
        zu2.r(textView, 1, 20.0f);
        i8.addView(textView, j3f.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        gzb.X(textView2, eyb.t6, aybVar);
        zu2.p(14.0f, 1, 2131746736, textView2, null);
        i8.addView(textView2, j3f.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        uiVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i9 = calendar.get(1);
        ev2 ev2Var = mj7.s1(glc.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ev2Var.g(timeUnit) << 1;
        final long g2 = mj7.s1(glc.t0).n4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(py7Var, j3f.l(0.5f, 0, 270));
        py7Var.setMinValue(0);
        py7Var.setMaxValue(365);
        py7Var.setWrapSelectorWheel(false);
        py7Var.setFormatter(new te(i9, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ny7 ny7Var = new ny7() {
            @Override
            public final void k(py7 py7Var4, int i10) {
                dk.g(ac.this, null, g, g2, i3, py7Var, py7Var2, py7Var3);
            }
        };
        py7Var.setOnValueChangedListener(ny7Var);
        py7Var2.setMinValue(0);
        py7Var2.setMaxValue(23);
        linearLayout.addView((View) py7Var2, j3f.l(0.2f, 0, 270));
        py7Var2.setFormatter(new e((byte) 23));
        py7Var2.setOnValueChangedListener(ny7Var);
        py7Var3.setMinValue(0);
        py7Var3.setMaxValue(59);
        py7Var3.setValue(0);
        py7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) py7Var3, j3f.l(0.3f, 0, 270));
        py7Var3.setOnValueChangedListener(ny7Var);
        if (j > 0 && j != 2147483646) {
            long j2 = 1000 * j;
            i4 = v02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                py7Var3.setValue(calendar.get(12));
                py7Var2.setValue(calendar.get(11));
                py7Var.setValue(timeInMillis);
            }
        } else {
            i4 = v02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i3, py7Var, py7Var2, py7Var3);
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        acVar.setBackground(wxb.e(v04, 8.0f));
        uiVar.addView(acVar, j3f.t(-1, 48, 83, 16, 15, 16, 4));
        final int i10 = i3;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i10;
                py7 py7Var4 = py7Var;
                vj vjVar = py7Var2;
                wj wjVar = py7Var3;
                boolean g3 = dk.g(null, null, j3, j4, b, py7Var4, vjVar, wjVar);
                long epochMilli = LocalDate.now().plusDays(py7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, vjVar.getValue());
                calendar2.set(12, wjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                bkVar.H((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((vy0) ckdVar.a).w0.run();
            }
        });
        t9f.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748182;
        } else {
            i6 = 2131746734;
        }
        acVar2.setText(ii6.M0(i6, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = bm.M(8.0f);
        int i11 = eyb.X5;
        int v05 = eyb.v0(null, i11, false);
        int v06 = eyb.v0(null, i5, false);
        xv9 g0 = eyb.g0(M, M, M, M, v05, v06, v06);
        czb M2 = gzb.M(i11);
        czb M3 = gzb.M(i5);
        acVar2.setBackground(g0);
        gzb.j(acVar2, g0, M2, M3, null);
        uiVar.addView(acVar2, j3f.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new c0(zArr, bkVar, ckdVar, (byte) 3));
        t9f.b(acVar2, 0.02f, 1.2f);
        vy0 vy0Var = (vy0) obj;
        vy0Var.N = uiVar;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(zArr));
        vy0Var.o0(i4);
        vy0Var.H(i4);
        return ckdVar;
    }

    public static de R(e eVar, ayb aybVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        gd6 gd6Var = new gd6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(ii6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new pj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        gd6Var.setText(spannableString);
        gd6Var.setTextSize(1, 16.0f);
        gzb.G(gd6Var, eyb.e5, aybVar);
        gzb.C(gd6Var, eyb.f5, aybVar);
        gd6Var.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
        gd6Var.setMovementMethod(new xl((byte) 0));
        gzb.X(gd6Var, eyb.d5, aybVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, eVar.getParentActivity());
        alertDialog$Builder.n(gd6Var);
        String M0 = ii6.M0(2131753971, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(ii6.M0(2131753969, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        return deVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, ayb aybVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        alertDialog$Builder.a.S = ii6.M0(2131748305, null);
        py7 py7Var = new py7(context, null);
        py7Var.setMinValue(0);
        py7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            py7Var.setValue(i);
        } else if (i == 30) {
            py7Var.setValue(16);
        } else if (i == 60) {
            py7Var.setValue(17);
        } else if (i == 3600) {
            py7Var.setValue(18);
        } else if (i == 86400) {
            py7Var.setValue(19);
        } else if (i == 604800) {
            py7Var.setValue(20);
        } else if (i == 0) {
            py7Var.setValue(0);
        }
        py7Var.setFormatter(new vg((byte) 8));
        alertDialog$Builder.n(py7Var);
        alertDialog$Builder.g(ii6.M0(2131751313, null), new o(encryptedChat, py7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, dyb dybVar, cyb cybVar) {
        cyb cybVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        gzb.F(editTextBoldCursor, eyb.o5, eyb.p5, eyb.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = ii6.M0(2131747969, null);
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        alertDialog$Builder.j(ii6.M0(2131751712, null), new kja((byte) 3));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(bm.V2(ii6.M0(2131751073, null)));
        } else {
            textView.setText(ii6.M0(2131751074, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
        int i3 = eyb.d5;
        gzb.X(textView, i3, null);
        linearLayout.addView(textView, j3f.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        gzb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(eyb.A6, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, j3f.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new gi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        o40.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        o40.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        o40.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        o40.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        o40.s(16711680, hashMap, "Red", 16711807, "Rose");
        o40.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        o40.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        o40.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        o40.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        o40.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        o40.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        o40.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        o40.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        o40.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        o40.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        o40.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        o40.s(65280, hashMap, "Green", 43115, "Jade");
        o40.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        o40.s(776785, hashMap, "Malachite", 10026904, "Mint");
        o40.s(11394989, hashMap, "Moss", 3234721, "Azure");
        o40.s(255, hashMap, "Blue", 18347, "Cobalt");
        o40.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        o40.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        o40.s(128, hashMap, "Navy", 3101086, "Sapphire");
        o40.s(7788522, hashMap, "Sky", 32896, "Teal");
        o40.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        o40.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        o40.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        o40.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        o40.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        o40.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        o40.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        o40.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        o40.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        o40.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        o40.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        o40.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        o40.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        o40.s(15653316, hashMap, "Almond", 16776656, "Cream");
        o40.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        o40.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        o40.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        o40.s(16777215, hashMap, "White", 8421504, "Gray");
        o40.s(0, hashMap, "Black", 15266260, "Chrome");
        o40.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        o40.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        o40.s(2499381, hashMap, "Steel", 5220413, "Apple");
        o40.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        o40.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (cybVar == null) {
            cybVar2 = eyb.A0().i(false);
        } else {
            cybVar2 = cybVar;
        }
        if (cybVar2 == null || (i2 = cybVar2.c) == 0) {
            i2 = bm.q(eyb.p0())[0];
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
            str = e37.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        yf yfVar = new yf(editTextBoldCursor, (byte) 2);
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(yfVar);
        eVar.showDialog(deVar);
        editTextBoldCursor.requestFocus();
        deVar.d(-1).setOnClickListener(new hi(eVar, editTextBoldCursor, cybVar, dybVar, deVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, zmc zmcVar) {
        if (activity == null) {
            return;
        }
        int v0 = eyb.v0(null, eyb.d5, false);
        int v02 = eyb.v0(null, eyb.b5, false);
        eyb.v0(null, eyb.sj, false);
        eyb.v0(null, eyb.wj, false);
        eyb.v0(null, eyb.y8, false);
        eyb.v0(null, eyb.A8, false);
        eyb.v0(null, eyb.c6, false);
        eyb.v0(null, eyb.Bi, false);
        eyb.v0(null, eyb.xi, false);
        eyb.v0(null, eyb.zi, false);
        vy0 i4 = dt8.i(activity, false, 1, null);
        i4.u0 = false;
        ?? py7Var = new py7(activity, null);
        ui uiVar = new ui(activity, py7Var);
        uiVar.setOrientation(0);
        uiVar.setWeightSum(1.0f);
        py7Var.setAllItemsCount(24);
        py7Var.setItemCount(5);
        py7Var.setTextColor(v0);
        py7Var.setGravity(5);
        py7Var.setTextOffset(-bm.M(12.0f));
        ?? py7Var2 = new py7(activity, null);
        py7Var2.setWrapSelectorWheel(true);
        py7Var2.setAllItemsCount(60);
        py7Var2.setItemCount(5);
        py7Var2.setTextColor(v0);
        py7Var2.setGravity(3);
        py7Var2.setTextOffset(bm.M(12.0f));
        final dh dhVar = new dh(i2, i3, (ti) py7Var, (vi) py7Var2, i, uiVar);
        uiVar.addView((View) py7Var, j3f.l(0.5f, 0, 270));
        py7Var.setFormatter(new vg((byte) 9));
        py7Var.setOnValueChangedListener(new ny7() {
            @Override
            public final void k(py7 py7Var3, int i5) {
                byte b = r2;
                dh dhVar2 = dhVar;
                switch (b) {
                    case 0:
                        dhVar2.a(Boolean.TRUE);
                        return;
                    default:
                        dhVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        uiVar.addView((View) py7Var2, j3f.l(0.5f, 0, 270));
        py7Var2.setFormatter(new vg((byte) 10));
        py7Var2.setOnValueChangedListener(new ny7() {
            @Override
            public final void k(py7 py7Var3, int i5) {
                byte b = r2;
                dh dhVar2 = dhVar;
                switch (b) {
                    case 0:
                        dhVar2.a(Boolean.TRUE);
                        return;
                    default:
                        dhVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        dhVar.a(Boolean.FALSE);
        wi wiVar = new wi(activity, py7Var, py7Var2);
        wiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        wiVar.addView(frameLayout, j3f.t(-1, -2, 51, 22, 0, 0, 4));
        wiVar.addView(uiVar, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o61 o61Var = new o61(null, activity, true);
        o61Var.setRoundRadius(24);
        o61Var.i(ii6.M0(2131745306, null), false, true);
        o61Var.setOnClickListener(new g5(r1, (byte) 1));
        wiVar.addView(o61Var, j3f.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = wiVar;
        i4.show();
        i4.setOnDismissListener(new xf(zmcVar, py7Var, py7Var2, (byte) 1));
        i4.o0(v02);
        i4.H(v02);
        vy0[] vy0VarArr = {i4};
    }

    public static de V(Activity activity, final long j, final long j2, String str, final Runnable runnable, ayb aybVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = mj7.s1(glc.t0).Z3;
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
            strArr = new String[]{ii6.M0(2131743171, null), ii6.M0(2131745000, null), ii6.M0(2131748441, null), ii6.M0(2131743170, null)};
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
            strArr = new String[]{ii6.M0(2131743170, null), ii6.M0(2131743171, null), ii6.M0(2131745000, null), ii6.M0(2131748441, null), ii6.M0(2131747463, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout k = zu2.k(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            mb9 mb9Var = new mb9(activity, aybVar);
            mb9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            mb9Var.setTag(Integer.valueOf(i3));
            a(mb9Var, eyb.a7, eyb.y5, aybVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            mb9Var.b(str3, z);
            k.addView(mb9Var);
            mb9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = mj7.s1(glc.t0).Z3.edit();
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
                        qx7.n(glc.t0).f(j3, j2);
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
                            qx7.n(glc.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            qx7.n(glc.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = glc.t0;
                            if (equals) {
                                qx7.n(i7).g(4);
                            } else {
                                qx7.n(i7).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z2 = true;
        }
        String M0 = ii6.M0(2131743172, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(ii6.M0(2131752564, null), null);
        return deVar;
    }

    public static de W(Context context, ayb aybVar, String[] strArr, int i, String str, String str2, fw2 fw2Var) {
        ayb aybVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    aybVar2 = aybVar;
                    z = true;
                    break;
                }
            }
        }
        aybVar2 = aybVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar2, context);
        int i3 = eyb.F5;
        alertDialog$Builder.l(i, 72, eyb.v0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder V2 = bm.V2(str);
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        if (z) {
            i2 = 2131746942;
        } else {
            i2 = 2131752884;
        }
        alertDialog$Builder.j(ii6.M0(i2, null), new ug(z, context, atomicBoolean, fw2Var, (byte) 0));
        alertDialog$Builder.g(ii6.M0(2131752879, null), new o(atomicBoolean, fw2Var, (byte) 6));
        deVar.setOnDismissListener(new bg(atomicBoolean, fw2Var, (byte) 1));
        return deVar;
    }

    public static void X(int i, long j, int i2, zmc zmcVar) {
        Y(i, j, i2, zmcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.zmc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.Y(int, long, int, zmc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, zmc zmcVar) {
        ayb s83Var;
        ayb aybVar;
        if (arrayList.isEmpty()) {
            zmcVar.a(new HashMap());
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
            long M1 = mj7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = si3.j(mj7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            e7b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && mj7.s1(i).a4.getLong(dt8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = bm.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.r0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        s83Var = S.getResourceProvider();
                        aybVar = s83Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) bm.V2(ii6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) bm.V2(ii6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', ii6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, ii6.M0(2131748272, null), spannableStringBuilder, ii6.M0(2131748285, null), ii6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, aybVar, zmcVar, v0, arrayList, hashMap), aybVar, true);
                        return true;
                    }
                } else {
                    aybVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) bm.V2(ii6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) bm.V2(ii6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', ii6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, ii6.M0(2131748272, null), spannableStringBuilder2, ii6.M0(2131748285, null), ii6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, aybVar, zmcVar, v0, arrayList, hashMap), aybVar, true);
                    return true;
                }
            }
            s83Var = new s83();
            aybVar = s83Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) bm.V2(ii6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) bm.V2(ii6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', ii6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, ii6.M0(2131748272, null), spannableStringBuilder22, ii6.M0(2131748285, null), ii6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, aybVar, zmcVar, v0, arrayList, hashMap), aybVar, true);
            return true;
        }
        zmcVar.a(hashMap);
        return false;
    }

    public static void a(mb9 mb9Var, int i, int i2, ayb aybVar) {
        for (int i3 = 0; i3 < mb9Var.getChildCount(); i3++) {
            View childAt = mb9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                gzb.O((RadioButton) childAt, i, i2, aybVar);
                return;
            }
        }
        mb9Var.a(eyb.u0(i, aybVar), eyb.u0(i2, aybVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = mj7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = si3.j(mj7.s1(i).P2(j));
        }
        if (M1 > 0 && M1 > mj7.s1(i).a4.getLong(dt8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(py7 py7Var, py7 py7Var2, py7 py7Var3) {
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
        py7Var3.setMaxValue(i7);
        py7Var3.setMinValue(i4);
        int value = py7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        py7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        py7Var2.setMinValue(i2);
        int value2 = py7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        py7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        py7Var.setMinValue(i3);
    }

    public static void b0(ck ckVar, de deVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            bm.w1(ckVar);
            String obj = ckVar.getText().toString();
            int i = eyb.a;
            dyb dybVar = new dyb();
            File h = a.h();
            dybVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            dybVar.a = obj;
            eyb.e0 = eyb.Z0(eyb.I.j0);
            dybVar.F = glc.t0;
            eyb.v1(dybVar, true, true, false);
            sv7.e().k(sv7.t4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), dybVar);
            deVar.dismiss();
            SharedPreferences e1 = mj7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), ii6.M0(2131751669, null), 1).show();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public static long c(o61 o61Var, py7 py7Var, py7 py7Var2, py7 py7Var3, py7 py7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((py7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (py7Var2.getValue() - 120) % 12);
        py7Var.setMinValue(1);
        py7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = py7Var.getValue();
        int value3 = py7Var3.getValue();
        int value4 = py7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (o61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            o61Var.setText(ii6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.de c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):de");
    }

    public static void d(py7 py7Var, py7 py7Var2, py7 py7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        py7Var3.setMinValue(i3);
        int value = py7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        py7Var2.setMinValue(i);
        int value2 = py7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        py7Var.setMinValue(i2);
    }

    public static void d0(Context context, ayb aybVar, String str, TLRPC.WebPage webPage, final zmc zmcVar, y72 y72Var) {
        final View view;
        Activity X = bm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final de[] deVarArr = new de[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        String M0 = ii6.M0(2131746795, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131746796, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = eyb.d5;
        gzb.X(editTextBoldCursor, i, aybVar);
        gzb.D(editTextBoldCursor, eyb.Gi, aybVar);
        editTextBoldCursor.setHint(ii6.M0(2131746794, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(eyb.k6, aybVar);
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
                hj hjVar = hj.this;
                String trim = hjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = dk.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    bm.C3(hjVar);
                    return true;
                }
                zmcVar.a(trim);
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable Y = eyb.Y(bm.M(22.0f), eyb.p1(0.06f, eyb.u0(i, aybVar)));
        czb K = gzb.K(0.06f, i);
        editTextBoldCursor.setBackground(Y);
        gzb.j(editTextBoldCursor, Y, K, null, aybVar);
        LinearLayout i2 = qs9.i(context, 1);
        i2.addView((View) editTextBoldCursor, j3f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i3 = d9d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            d9d d9dVar = new d9d(context, aybVar);
            d9dVar.setWebPage(webPage);
            i2.addView(d9dVar, j3f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(i2);
        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
        alertDialog$Builder.j(ii6.M0(2131751313, null), new o(editTextBoldCursor, zmcVar, (byte) 8));
        alertDialog$Builder.g(ii6.M0(2131752564, null), new vg((byte) 7));
        if (y72Var != null) {
            alertDialog$Builder.h(ii6.M0(2131751557, null), new m0(y72Var, (byte) 14));
        }
        deVarArr[0] = deVar;
        deVar.k0 = false;
        deVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        deVarArr[0].setOnShowListener(new ch(editTextBoldCursor, (byte) 0));
        deVarArr[0].show();
        TextView textView = (TextView) deVarArr[0].d(-3);
        if (textView != null) {
            gzb.X(textView, eyb.k7, null);
        }
    }

    public static void e(TextView textView, py7 py7Var, fj fjVar, gj gjVar) {
        String str;
        String str2;
        int value = py7Var.getValue();
        int value2 = fjVar.getValue();
        int value3 = gjVar.getValue();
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
            str = ii6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = ii6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = ii6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(ii6.a0(null, null, 2131746816, ii6.a0(null, null, 2131746815, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = ii6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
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
                    deVar.U = ii6.M0(2131748476, null);
                    break;
                case 1:
                    deVar.U = ii6.M0(2131746234, null);
                    break;
                case 2:
                    deVar.U = ii6.M0(2131751707, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        deVar.U = ii6.M0(2131752230, null);
                        break;
                    } else {
                        deVar.U = ii6.M0(2131749110, null);
                        break;
                    }
                case 4:
                    deVar.U = ii6.M0(2131743286, null);
                    break;
                case 5:
                    deVar.U = ii6.M0(2131747772, null);
                    alertDialog$Builder.g(ii6.M0(2131748042, null), new i6(eVar, (byte) 1));
                    break;
                case 6:
                    if (z) {
                        deVar.U = ii6.M0(2131752228, null);
                        break;
                    } else {
                        deVar.U = ii6.M0(2131749108, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        deVar.U = ii6.M0(2131754357, null);
                        break;
                    } else {
                        deVar.U = ii6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    deVar.U = ii6.M0(2131742299, null);
                    break;
                case '\n':
                    deVar.U = ii6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        deVar.U = ii6.M0(2131752231, null);
                        break;
                    } else {
                        deVar.U = ii6.M0(2131749111, null);
                        break;
                    }
                case 14:
                    if (z) {
                        deVar.U = ii6.M0(2131752229, null);
                        break;
                    } else {
                        deVar.U = ii6.M0(2131749109, null);
                        break;
                    }
                case 15:
                    deVar.S = ii6.M0(2131752242, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        deVar.U = ii6.M0(2131752244, null);
                        break;
                    } else {
                        deVar.U = ii6.M0(2131752243, null);
                        break;
                    }
                case 16:
                    deVar.S = ii6.M0(2131752242, null);
                    deVar.U = ii6.M0(2131743315, null);
                    break;
                case 17:
                    if (z) {
                        deVar.U = ii6.M0(2131752227, null);
                        break;
                    } else {
                        deVar.U = ii6.M0(2131749107, null);
                        break;
                    }
                case 18:
                    deVar.U = ii6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        deVar.U = ii6.M0(2131748832, null);
                        break;
                    } else if (z) {
                        deVar.U = ii6.M0(2131748833, null);
                        break;
                    } else {
                        deVar.U = ii6.M0(2131748830, null);
                        break;
                    }
                case 20:
                    deVar.S = ii6.M0(2131742860, null);
                    deVar.U = ii6.M0(2131742930, null);
                    break;
                default:
                    deVar.U = ii6.M0(2131751064, null) + "\n" + tL_error.text;
                    break;
            }
            o40.v(null, 2131747473, alertDialog$Builder, null);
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
                    user = mj7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                bm.g3(new be7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static de f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, zmc zmcVar, ayb aybVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            zmcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, activity);
        dj2[] dj2VarArr = new dj2[1];
        boolean[] zArr = {false};
        ac acVar = new ac(activity, (byte) 10);
        sv7.i(acVar);
        gzb.X(acVar, eyb.d5, aybVar);
        acVar.setTextSize(1, 16.0f);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        acVar.setGravity(i | 48);
        acVar.setText(charSequence);
        mi miVar = new mi(activity, dj2VarArr, (byte) 1);
        de deVar = alertDialog$Builder.a;
        deVar.H = (byte) 6;
        alertDialog$Builder.n(miVar);
        TextView textView = new TextView(activity);
        zu2.s(textView, eyb.y8, aybVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (ii6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (ii6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        miVar.addView(textView, j3f.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (ii6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        miVar.addView(acVar, j3f.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            dj2 dj2Var = new dj2(1, aybVar, activity);
            dj2VarArr[0] = dj2Var;
            int i7 = eyb.c6;
            xv9 c0 = eyb.c0(eyb.u0(i7, aybVar), 7, bm.M(12.0f));
            czb M2 = gzb.M(i7);
            dj2Var.setBackground(c0);
            gzb.j(dj2Var, c0, null, M2, aybVar);
            dj2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (ii6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            dj2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            dj2VarArr[0].e(charSequence2, "", false, false, false);
            dj2 dj2Var2 = dj2VarArr[0];
            if (ii6.a0) {
                i6 = bm.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = bm.M(12.0f);
            if (ii6.a0) {
                M = 0;
            } else {
                M = bm.M(4.0f);
            }
            dj2Var2.setPadding(i6, M3, M, bm.M(12.0f));
            miVar.addView(dj2VarArr[0], j3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            dj2VarArr[0].setOnClickListener(new xe(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new ye((byte) 0, zmcVar, zArr));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        if (z) {
            deVar.V0 = true;
        }
        deVar.show();
        return deVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, py7 py7Var, py7 py7Var2, py7 py7Var3) {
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
        int value = py7Var.getValue();
        int value2 = py7Var2.getValue();
        int value3 = py7Var3.getValue();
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
        py7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            py7Var.setMaxValue(i3);
        }
        int value4 = py7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        py7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            py7Var2.setMaxValue(i10);
        }
        int value5 = py7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        py7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            py7Var3.setMaxValue(i9);
        }
        int value6 = py7Var3.getValue();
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
            textView.setText(ii6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = ii6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = ii6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = ii6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = ii6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(ii6.a0("VoipChannelScheduleInfo", null, 2131743017, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(ii6.a0("VoipGroupScheduleInfo", null, 2131742896, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.tl7 r37, defpackage.ayb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, tl7, ayb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (si3.y(j) && (M0 = mj7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !bf2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = mj7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = am7.a0(i).H0(M0.id, bf2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, ii6.M0(2131744936, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(gw1 gw1Var, bb7 bb7Var, long j, ayb aybVar, on1 on1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (gw1Var.getParentActivity() != null && bb7Var != null) {
            k5 accountInstance = gw1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = mj7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = mj7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, gw1Var.getParentActivity());
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                deVar.O = new o1(on1Var, (byte) 3);
                deVar.S = ii6.M0(2131753678, null);
                if (user != null) {
                    deVar.U = bm.V2(ii6.a0("BlockUserReplyAlert", null, 2131753672, tlc.k(user, true)));
                } else {
                    deVar.U = bm.V2(ii6.a0("BlockUserReplyAlert", null, 2131753672, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(gw1Var.getParentActivity());
                linearLayout.setOrientation(1);
                dj2[] dj2VarArr = {new dj2(1, aybVar, gw1Var.getParentActivity())};
                dj2VarArr[0].setBackgroundDrawable(eyb.K0(false));
                dj2VarArr[0].setTag(0);
                dj2VarArr[0].e(ii6.M0(2131751461, null), "", true, false, false);
                dj2 dj2Var = dj2VarArr[0];
                if (ii6.a0) {
                    M = bm.M(16.0f);
                } else {
                    M = bm.M(8.0f);
                }
                if (ii6.a0) {
                    M2 = bm.M(8.0f);
                } else {
                    M2 = bm.M(16.0f);
                }
                dj2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(dj2VarArr[0], j3f.o(-1, -2));
                dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(ii6.M0(2131753681, null), new ei(user, accountInstance, gw1Var, chat, bb7Var, dj2VarArr, aybVar));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                gw1Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    gzb.X(textView, eyb.k7, null);
                }
            }
        }
    }

    public static de i(Activity activity, zj zjVar) {
        if (glc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        de deVar = alertDialog$Builder.a;
        fd fdVar = deVar.J0;
        de[] deVarArr = new de[1];
        LinearLayout k = zu2.k(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (glc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = glc.h(i).f();
                ad0 ad0Var = l5Var.e;
                ad0Var.q(f);
                l5Var.a.l(by2.m(0, f.first_name, f.last_name), false);
                mf0 mf0Var = l5Var.c;
                mf0Var.getImageReceiver().d = i;
                mf0Var.g(f, ad0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                l5Var.setBackgroundDrawable(eyb.K0(false));
                k.addView(l5Var, j3f.o(-1, 50));
                l5Var.setOnClickListener(new c0(deVarArr, fdVar, zjVar, (byte) 4));
            }
        }
        deVar.S = ii6.M0(2131745305, null);
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(ii6.M0(2131752564, null), null);
        deVarArr[0] = deVar;
        return deVar;
    }

    public static void i0(Context context, int i, long j) {
        vy0 g = qs9.g(1, null, context, false);
        LinearLayout i2 = qs9.i(context, 1);
        i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i2.addView(frameLayout, j3f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232800);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, j3f.e(-1, -1, 17));
        int M = bm.M(80.0f);
        int i3 = eyb.xi;
        ShapeDrawable H = eyb.H(M, eyb.v0(null, i3, false));
        czb M2 = gzb.M(i3);
        frameLayout2.setBackground(H);
        gzb.j(frameLayout2, H, M2, null, null);
        frameLayout.addView(frameLayout2, j3f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i4 = eyb.A6;
        zu2.s(textView, i4, null, 1, 20.0f);
        textView.setText(ii6.M0(2131752599, null));
        textView.setGravity(17);
        TextView m = dt8.m(i2, textView, j3f.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        gzb.X(m, i4, null);
        m.setTextSize(1, 14.0f);
        qs9.q(null, null, 2131752600, new Object[]{si3.k(i, j)}, m);
        m.setGravity(17);
        i2.addView(m, j3f.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        o61 o61Var = new o61(null, context, true);
        o61Var.i(ii6.M0(2131752601, null), false, true);
        i2.addView(o61Var, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        g.N = i2;
        o61Var.setOnClickListener(new di(i, o61Var, g, j));
        g.G();
        g.show();
    }

    public static de j(Context context, ayb aybVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        String M0 = ii6.M0(2131754228, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        int i = eyb.F5;
        alertDialog$Builder.l(2131624119, 72, eyb.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(ii6.M0(2131746942, null), new kh(context, (byte) 0));
        alertDialog$Builder.g(ii6.M0(2131751731, null), null);
        return deVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = ii6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ii6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = ii6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.a0("FloodWaitTime", null, 2131750640, G);
            alertDialog$Builder.j(ii6.M0(2131747473, null), null);
            eVar.showDialog(deVar, true, null);
        }
    }

    public static void k(Context context, ayb aybVar, bk bkVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = eyb.d5;
        if (aybVar != null) {
            v0 = aybVar.f(i);
            v02 = aybVar.f(eyb.b5);
            aybVar.f(eyb.sj);
            aybVar.f(eyb.wj);
            aybVar.f(eyb.y8);
            aybVar.f(eyb.A8);
            aybVar.f(eyb.c6);
            v03 = aybVar.f(eyb.Bi);
            v04 = aybVar.f(eyb.xi);
            v05 = aybVar.f(eyb.zi);
        } else {
            v0 = eyb.v0(null, i, false);
            v02 = eyb.v0(null, eyb.b5, false);
            eyb.v0(null, eyb.sj, false);
            eyb.v0(null, eyb.wj, false);
            eyb.v0(null, eyb.y8, false);
            eyb.v0(null, eyb.A8, false);
            eyb.v0(null, eyb.c6, false);
            v03 = eyb.v0(null, eyb.Bi, false);
            v04 = eyb.v0(null, eyb.xi, false);
            v05 = eyb.v0(null, eyb.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        int i4 = v02;
        int i5 = v03;
        ckd ckdVar = new ckd(context, aybVar);
        Object obj = ckdVar.a;
        ((vy0) obj).u0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        kj kjVar = new kj(context, aybVar, iArr);
        kjVar.setMinValue(0);
        kjVar.setMaxValue(16);
        kjVar.setTextColor(v0);
        kjVar.setValue(0);
        kjVar.setFormatter(new jh(iArr, (byte) 0));
        lj ljVar = new lj(context, kjVar, (byte) 0);
        ljVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ljVar.addView(frameLayout, j3f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131753863, null));
        textView.setTextColor(v0);
        zu2.r(textView, 1, 20.0f);
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ljVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        mj mjVar = new mj(context, true, true, false, (byte) 0);
        linearLayout.addView(kjVar, j3f.l(1.0f, 0, 270));
        mjVar.setPadding(0, 0, 0, 0);
        mjVar.setGravity(17);
        mjVar.setTextColor(i5);
        mjVar.setTextSize(bm.M(14.0f));
        mjVar.setTypeface(bm.o());
        int M = bm.M(8.0f);
        mjVar.setBackgroundDrawable(eyb.g0(M, M, M, M, i2, i3, i3));
        ljVar.addView(mjVar, j3f.t(-1, 48, 83, 16, 15, 16, 16));
        mjVar.setText(ii6.M0(2131751393, null));
        kjVar.setOnValueChangedListener(new m0(mjVar, (byte) 15));
        mjVar.setOnClickListener(new wg(iArr, kjVar, bkVar, ckdVar, (byte) 1));
        vy0 vy0Var = (vy0) obj;
        vy0Var.N = ljVar;
        vy0Var.show();
        vy0Var.o0(i4);
        vy0Var.H(i4);
    }

    public static void k0(Context context, ayb aybVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = mj7.s1(i).b2(j);
        LinearLayout i2 = qs9.i(context, 1);
        i2.addView(new s3b(context, starGift, b2), j3f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        gzb.X(textView, eyb.d5, aybVar);
        textView.setTextSize(1, 16.0f);
        qs9.q(null, null, 2131749332, new Object[]{si3.G(null, null, b2)}, textView);
        i2.addView(textView, j3f.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(ii6.M0(2131749333, null), new oe(runnable, (byte) 1));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    public static ckd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, zmc zmcVar, Runnable runnable, boolean z, boolean z2, ayb aybVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        ckd ckdVar = new ckd(context, aybVar);
        Object obj = ckdVar.a;
        ((vy0) obj).u0 = false;
        py7 py7Var = new py7(context, aybVar);
        py7Var.setTextOffset(bm.M(10.0f));
        py7Var.setItemCount(5);
        py7 py7Var2 = new py7(context, aybVar);
        py7Var2.setItemCount(5);
        py7Var2.setTextOffset(-bm.M(10.0f));
        py7 py7Var3 = new py7(context, aybVar);
        py7Var3.setItemCount(5);
        py7Var3.setTextOffset(-bm.M(24.0f));
        cj cjVar = new cj(context, py7Var, py7Var2, py7Var3);
        cjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        cjVar.addView(frameLayout, j3f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        zu2.s(textView, eyb.d5, aybVar, 1, 20.0f);
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        cjVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        se seVar = new se(py7Var3, i7, py7Var, py7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(py7Var, j3f.l(0.25f, 0, 270));
        py7Var.setMinValue(1);
        py7Var.setMaxValue(31);
        py7Var.setWrapSelectorWheel(false);
        py7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(seVar, (byte) 9);
        py7Var.setOnScrollListener(m0Var);
        py7Var2.setMinValue(0);
        py7Var2.setMaxValue(11);
        py7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(py7Var2, j3f.l(0.5f, 0, 270));
        py7Var2.setFormatter(new e((byte) 17));
        py7Var2.setOnScrollListener(m0Var);
        py7Var3.setMinValue(i3);
        py7Var3.setMaxValue(i7);
        py7Var3.setWrapSelectorWheel(false);
        py7Var3.setFormatter(new te(i7, (byte) 0));
        linearLayout.addView(py7Var3, j3f.l(0.25f, 0, 270));
        py7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            py7Var.setValue(tL_birthday.day);
            py7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                py7Var3.setValue(tL_birthday.year);
            } else {
                py7Var3.setValue(i7);
            }
        } else {
            py7Var.setValue(calendar.get(5));
            py7Var2.setValue(calendar.get(2));
            py7Var3.setValue(i7);
        }
        seVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            gd6 gd6Var = new gd6(context, null);
            gd6Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            gd6Var.setTextSize(1, 13.0f);
            gzb.X(gd6Var, eyb.k5, aybVar);
            gzb.G(gd6Var, eyb.Rc, aybVar);
            gd6Var.setGravity(17);
            frameLayout2.addView(gd6Var, j3f.e(-2, -2, 17));
            cjVar.addView(frameLayout2, j3f.o(-1, -2));
            int i8 = glc.t0;
            be beVar = new be(i8, gd6Var, (byte) 1);
            beVar.run();
            sv7.f(i8).h(frameLayout2, sv7.m0, new ah2(beVar, (byte) 3));
            by2.r(i8).D(false);
        }
        if (z) {
            o61 o61Var = new o61(aybVar, context, false);
            o61Var.i(ii6.M0(2131751629, null), false, true);
            o61Var.setOnClickListener(new ue(py7Var3, i7, seVar, (byte) 0));
            cjVar.addView(o61Var, j3f.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView2.setGravity(17);
        gzb.X(textView2, eyb.Bi, aybVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(str2);
        int M = bm.M(24.0f);
        int i9 = eyb.xi;
        int u0 = eyb.u0(i9, aybVar);
        int i10 = eyb.zi;
        int u02 = eyb.u0(i10, aybVar);
        xv9 g0 = eyb.g0(M, M, M, M, u0, u02, u02);
        czb M2 = gzb.M(i9);
        czb M3 = gzb.M(i10);
        textView2.setBackground(g0);
        gzb.j(textView2, g0, M2, M3, aybVar);
        t9f.b(textView2, 0.02f, 1.2f);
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
        cjVar.addView(textView2, j3f.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new ve(py7Var, py7Var2, py7Var3, i7, ckdVar, zmcVar));
        if (z2) {
            o61 o61Var2 = new o61(aybVar, context, false);
            o61Var2.i(ii6.M0(2131753701, null), false, true);
            o61Var2.f();
            o61Var2.setOnClickListener(new t(ckdVar, zmcVar, (byte) 12));
            cjVar.addView(o61Var2, j3f.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((vy0) obj).N = cjVar;
        return ckdVar;
    }

    public static void l0(Context context, ayb aybVar, String str, boolean z, final smc smcVar) {
        int i;
        if (!bm.F1(context)) {
            return;
        }
        final de[] deVarArr = new de[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        String M0 = ii6.M0(2131747421, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = eyb.d5;
        gzb.X(textView, i2, aybVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
        ShapeDrawable Y = eyb.Y(bm.M(22.0f), eyb.p1(0.06f, eyb.u0(i2, aybVar)));
        czb K = gzb.K(0.06f, i2);
        textView.setBackground(Y);
        gzb.j(textView, Y, K, null, aybVar);
        final dj2 dj2Var = new dj2(1, aybVar, context);
        dj2Var.setMultiline(true);
        dj2Var.getTextView().getLayoutParams().width = -1;
        dj2Var.getTextView().setSingleLine(false);
        dj2Var.getTextView().setMaxLines(3);
        dj2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752852;
        } else {
            i = 2131752851;
        }
        dj2Var.e(ii6.M0(i, null), "", false, false, false);
        dj2Var.setOnClickListener(new le(dj2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, j3f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(dj2Var, j3f.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
        alertDialog$Builder.j(ii6.M0(2131747459, null), new vd() {
            @Override
            public final void o(de deVar2, int i3) {
                byte b = r4;
                de[] deVarArr2 = deVarArr;
                dj2 dj2Var2 = dj2Var;
                smc smcVar2 = smcVar;
                switch (b) {
                    case 0:
                        smcVar2.a(Boolean.TRUE, Boolean.valueOf(dj2Var2.b()));
                        de deVar3 = deVarArr2[0];
                        if (deVar3 != null) {
                            deVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        smcVar2.a(Boolean.FALSE, Boolean.valueOf(dj2Var2.b()));
                        de deVar4 = deVarArr2[0];
                        if (deVar4 != null) {
                            deVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(ii6.M0(2131752564, null), new vd() {
            @Override
            public final void o(de deVar2, int i3) {
                byte b = r4;
                de[] deVarArr2 = deVarArr;
                dj2 dj2Var2 = dj2Var;
                smc smcVar2 = smcVar;
                switch (b) {
                    case 0:
                        smcVar2.a(Boolean.TRUE, Boolean.valueOf(dj2Var2.b()));
                        de deVar3 = deVarArr2[0];
                        if (deVar3 != null) {
                            deVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        smcVar2.a(Boolean.FALSE, Boolean.valueOf(dj2Var2.b()));
                        de deVar4 = deVarArr2[0];
                        if (deVar4 != null) {
                            deVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        deVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, u11 u11Var, TLRPC.WebPage webPage, ayb aybVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!bm.F1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!v11.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = v11.d(str, z);
            yg2 yg2Var = new yg2(context, str, j, z2, u11Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
            String M0 = ii6.M0(2131747421, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = eyb.d5;
            gzb.X(textView, i, aybVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
            ShapeDrawable Y = eyb.Y(bm.M(22.0f), eyb.p1(0.06f, eyb.u0(i, aybVar)));
            czb K = gzb.K(0.06f, i);
            textView.setBackground(Y);
            gzb.j(textView, Y, K, null, aybVar);
            LinearLayout i2 = qs9.i(context, 1);
            i2.addView(textView, j3f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i3 = d9d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                d9d d9dVar = new d9d(context, aybVar);
                d9dVar.setWebPage(webPage);
                i2.addView(d9dVar, j3f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(i2);
            deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
            alertDialog$Builder.j(ii6.M0(2131747459, null), new m0(yg2Var, (byte) 16));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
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
        v11.t(context, parse, z5, z2, z6, u11Var, null, false, true, false, false);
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
        gd6 gd6Var = new gd6(context, null);
        sv7.i(gd6Var);
        gzb.X(gd6Var, eyb.d5, null);
        gzb.G(gd6Var, eyb.Rc, null);
        gd6Var.setTextSize(1, 16.0f);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gd6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        de deVar = alertDialog$Builder.a;
        deVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.s(bm.M(18.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(20.0f));
        if (ii6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(mf0Var, j3f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        wva wvaVar = new wva(context);
        gzb.W(wvaVar, eyb.y8, null);
        wvaVar.setTextSize(20);
        wvaVar.setTypeface(bm.o());
        if (ii6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        wvaVar.setGravity(i3 | 16);
        wvaVar.setEllipsizeByGradient(true);
        wvaVar.l(user.first_name, false);
        if (user.scam) {
            wvaVar.i(eyb.d1);
        } else if (user.fake) {
            wvaVar.i(eyb.e1);
        } else if (user.verified) {
            Drawable e = o40.e(context, 2131232826);
            int i11 = eyb.t9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            gzb.x(wvaVar, e, i11, null, mode);
            Drawable e2 = o40.e(context, 2131232827);
            gzb.x(wvaVar, e2, eyb.u9, null, mode);
            wvaVar.i(new lp2(e, e2));
        }
        TextView textView = new TextView(context);
        gzb.X(textView, eyb.g5, null);
        dt8.x(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (ii6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new ne(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(ii6.M0(2131748046, null).concat("  "));
        ip2 ip2Var = new ip2(2131230878, 0);
        ip2Var.n = 1;
        ip2Var.c(bm.M(10.0f));
        valueOf.setSpan(ip2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = ii6.a0;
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
        frameLayout.addView(wvaVar, j3f.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = ii6.a0;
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
        frameLayout.addView(textView, j3f.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (ii6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(gd6Var, j3f.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (tlc.B(user)) {
            ad0Var.p = 0.8f;
            ad0Var.f(12);
            r5 = 0;
            mf0Var.n(null, null, ad0Var, user);
        } else {
            r5 = 0;
            ad0Var.p = 1.0f;
            eVar.getCurrentAccount();
            ad0Var.q(user);
            mf0Var.g(user, ad0Var);
        }
        alertDialog$Builder.j(ii6.M0(2131744475, r5), new oe(runnable, (byte) 0));
        alertDialog$Builder.g(ii6.M0(2131752564, r5), r5);
        eVar.showDialog(deVar, false, new pe(runnable2, (byte) 0));
        gd6Var.setText(bm.Q2(ii6.M0(2131752871, r5), -1, 0, new qe(deVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static ckd o(Activity activity, tl7 tl7Var, ayb aybVar) {
        if (activity == null) {
            return null;
        }
        ckd ckdVar = new ckd(activity, aybVar);
        Object obj = ckdVar.a;
        ((vy0) obj).u0 = false;
        py7 py7Var = new py7(activity, aybVar);
        py7Var.setTextOffset(bm.M(10.0f));
        py7Var.setItemCount(5);
        py7 py7Var2 = new py7(activity, aybVar);
        py7Var2.setItemCount(5);
        py7Var2.setTextOffset(-bm.M(10.0f));
        py7 py7Var3 = new py7(activity, aybVar);
        py7Var3.setItemCount(5);
        py7Var3.setTextOffset(-bm.M(24.0f));
        ui uiVar = new ui(activity, py7Var, py7Var2, py7Var3, (byte) 6);
        uiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        uiVar.addView(frameLayout, j3f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(ii6.M0(2131752091, null));
        zu2.s(textView, eyb.d5, aybVar, 1, 20.0f);
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        uiVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        ac acVar = new ac(activity, (byte) 7);
        linearLayout.addView(py7Var, j3f.l(0.25f, 0, 270));
        py7Var.setMinValue(1);
        py7Var.setMaxValue(31);
        py7Var.setWrapSelectorWheel(false);
        py7Var.setFormatter(new vg((byte) 11));
        lg lgVar = new lg(py7Var, py7Var2, py7Var3, (byte) 2);
        py7Var.setOnValueChangedListener(lgVar);
        py7Var2.setMinValue(0);
        py7Var2.setMaxValue(11);
        py7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(py7Var2, j3f.l(0.5f, 0, 270));
        py7Var2.setFormatter(new vg((byte) 12));
        py7Var2.setOnValueChangedListener(lgVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        py7Var3.setMinValue(i);
        py7Var3.setMaxValue(i2);
        py7Var3.setWrapSelectorWheel(false);
        py7Var3.setFormatter(new vg((byte) 13));
        linearLayout.addView(py7Var3, j3f.l(0.25f, 0, 270));
        py7Var3.setOnValueChangedListener(lgVar);
        py7Var.setValue(31);
        py7Var2.setValue(12);
        py7Var3.setValue(i2);
        b(py7Var, py7Var2, py7Var3);
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        gzb.X(acVar, eyb.Bi, aybVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        acVar.setText(ii6.M0(2131748786, null));
        int M = bm.M(8.0f);
        int i3 = eyb.xi;
        int u0 = eyb.u0(i3, aybVar);
        int i4 = eyb.zi;
        int u02 = eyb.u0(i4, aybVar);
        xv9 g0 = eyb.g0(M, M, M, M, u0, u02, u02);
        czb M2 = gzb.M(i3);
        czb M3 = gzb.M(i4);
        acVar.setBackground(g0);
        gzb.j(acVar, g0, M2, M3, aybVar);
        uiVar.addView(acVar, j3f.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new rg(py7Var, py7Var2, py7Var3, calendar, tl7Var, ckdVar, (byte) 2));
        ((vy0) obj).N = uiVar;
        return ckdVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, u11 u11Var, TLRPC.WebPage webPage, ayb aybVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof gw1) {
                j = ((gw1) eVar).y8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, u11Var, webPage, aybVar);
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
        if (eVar.getParentActivity() != null && user != null && !tlc.z(user) && glc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = ii6.M0(2131743167, null);
                a0 = ii6.a0("VideoCallAlert", null, 2131743168, tlc.r(user));
            } else {
                M0 = ii6.M0(2131752606, null);
                a0 = ii6.a0("CallAlert", null, 2131752607, tlc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            sv7.i(textView);
            gzb.X(textView, eyb.d5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (ii6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(bm.V2(a0));
            ad0 ad0Var = new ad0((ayb) null);
            ad0Var.s(bm.M(12.0f));
            ad0Var.p = 1.0f;
            eVar.getCurrentAccount();
            ad0Var.q(user);
            mf0 mf0Var = new mf0(parentActivity);
            mf0Var.setRoundRadius(bm.M(20.0f));
            mf0Var.g(user, ad0Var);
            if (ii6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(mf0Var, j3f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            zu2.s(textView2, eyb.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (ii6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = ii6.a0;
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
            frameLayout.addView(textView2, j3f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (ii6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, j3f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(ii6.M0(2131752609, null), new vh(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, ayb aybVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = mj7.s1(i).i3;
        if ((i2 & 1) != 0) {
            o40.t(null, 2131748404, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            o40.t(null, 2131748406, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            o40.t(null, 2131748402, arrayList, 3, arrayList2);
        }
        arrayList.add(ii6.M0(2131748405, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, activity);
        alertDialog$Builder.a.S = ii6.M0(2131748403, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            mb9 mb9Var = new mb9(activity, aybVar);
            mb9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            mb9Var.setTag(Integer.valueOf(i3));
            a(mb9Var, eyb.a7, eyb.y5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (hoa.k0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            mb9Var.b(charSequence, z2);
            int i4 = eyb.c6;
            xv9 c0 = eyb.c0(eyb.v0(null, i4, false), 2, -1);
            czb M = gzb.M(i4);
            mb9Var.setBackground(c0);
            gzb.j(mb9Var, c0, null, M, null);
            linearLayout.addView(mb9Var);
            mb9Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        }
        de o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.rl7 r37, defpackage.ayb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, rl7, ayb):void");
    }

    public static void q0(int i, ayb aybVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, eVar.getParentActivity());
            String M0 = ii6.M0(2131743474, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (i == 1) {
                deVar.U = ii6.M0(2131751046, null);
            } else if (i == 2) {
                deVar.U = ii6.M0(2131751058, null);
            } else if (i == 3) {
                deVar.U = ii6.M0(2131751052, null);
            } else if (i == 4) {
                deVar.U = ii6.M0(2131751045, null);
            } else if (i == 5) {
                deVar.U = ii6.M0(2131751057, null);
            } else if (i == 6) {
                deVar.U = ii6.M0(2131751051, null);
            } else if (i == 7) {
                deVar.U = ii6.M0(2131751049, null);
            } else if (i == 8) {
                deVar.U = ii6.M0(2131751050, null);
            } else if (i == 9) {
                deVar.U = ii6.M0(2131751041, null);
            } else if (i == 10) {
                deVar.U = ii6.M0(2131751053, null);
            } else if (i == 11) {
                deVar.U = ii6.M0(2131751042, null);
            } else if (i == 12) {
                deVar.U = ii6.M0(2131751054, null);
            } else if (i == 13) {
                deVar.U = ii6.M0(2131751039, null);
            } else if (i == 14) {
                deVar.U = ii6.M0(2131751040, null);
            } else if (i == 15) {
                deVar.U = ii6.M0(2131751047, null);
            } else if (i == 16) {
                deVar.U = ii6.M0(2131751048, null);
            } else if (i == 17) {
                deVar.U = ii6.M0(2131751059, null);
            } else if (i == 18) {
                deVar.U = ii6.M0(2131751060, null);
            } else if (i == 19) {
                deVar.U = ii6.M0(2131751055, null);
            } else if (i == 20) {
                deVar.U = ii6.M0(2131751056, null);
            } else if (i == 21) {
                deVar.U = ii6.M0(2131751043, null);
            } else if (i == 22) {
                deVar.U = ii6.M0(2131751044, null);
            }
            alertDialog$Builder.j(ii6.M0(2131747473, null), null);
            eVar.showDialog(deVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, rl7 rl7Var) {
        ayb aybVar;
        if (eVar != null) {
            aybVar = eVar.getResourceProvider();
        } else {
            aybVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, rl7Var, aybVar);
    }

    public static de r0(e eVar, String str, String str2, ayb aybVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            de deVar = L(eVar.getParentActivity(), str, str2, null, null, aybVar).a;
            eVar.showDialog(deVar);
            return deVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.rl7 r53, final defpackage.ayb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, rl7, ayb):void");
    }

    public static de s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        de M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.d(-1)) != null) {
            gzb.X(textView, eyb.k7, null);
        }
        return M;
    }

    public static de t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, ayb aybVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = mj7.s1(glc.t0).Z3;
        final String p = qx7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = e37.g("color_", p, sharedPreferences, -16776961);
            } else if (si3.y(j)) {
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
        LinearLayout k = zu2.k(activity, 1);
        String[] strArr = {ii6.M0(2131751971, null), ii6.M0(2131751976, null), ii6.M0(2131751965, null), ii6.M0(2131751977, null), ii6.M0(2131751978, null), ii6.M0(2131751979, null), ii6.M0(2131751967, null), ii6.M0(2131751972, null), ii6.M0(2131751966, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            mb9 mb9Var = new mb9(activity, aybVar);
            mb9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            mb9Var.setTag(Integer.valueOf(i4));
            int i5 = evb.e[i4];
            mb9Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == evb.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            mb9Var.b(str, z);
            k.addView(mb9Var);
            mb9Var.setOnClickListener(new hg(k, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, activity);
        String M0 = ii6.M0(2131748707, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(ii6.M0(2131745184, null), new vd() {
            @Override
            public final void o(de deVar2, int i6) {
                SharedPreferences.Editor edit = mj7.s1(glc.t0).Z3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(o40.j("color_", p), iArr2[0]);
                    qx7.n(glc.t0).f(j3, j2);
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
                    qx7.n(glc.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(ii6.M0(2131748706, null), new fg(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(ii6.M0(2131751559, null), new o(p, runnable, (byte) 5));
        }
        return deVar;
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
        String M0 = ii6.M0(2131751747, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.a0("ContactNotRegistered", null, 2131751748, by2.m(0, str, str2));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        alertDialog$Builder.j(ii6.M0(2131748895, null), new uf((byte) 0, str3, eVar));
        eVar.showDialog(deVar);
    }

    public static de u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = ii6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = str;
        alertDialog$Builder.j(ii6.M0(2131747473, null), null);
        if (z) {
            alertDialog$Builder.g(ii6.M0(2131743379, null), new kh(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final tl7 tl7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = eyb.F5;
        alertDialog$Builder.l(2131624121, 72, eyb.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = bm.V2(ii6.M0(2131751733, null));
        alertDialog$Builder.j(ii6.M0(2131751732, null), new vd() {
            @Override
            public final void o(de deVar, int i2) {
                byte b = r2;
                tl7 tl7Var2 = tl7Var;
                switch (b) {
                    case 0:
                        tl7Var2.a(1);
                        return;
                    default:
                        tl7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(ii6.M0(2131751731, null), new vd() {
            @Override
            public final void o(de deVar, int i2) {
                byte b = r2;
                tl7 tl7Var2 = tl7Var;
                switch (b) {
                    case 0:
                        tl7Var2.a(1);
                        return;
                    default:
                        tl7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(py7 py7Var, py7 py7Var2, py7 py7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, py7Var2.getValue());
        calendar.set(1, py7Var3.getValue());
        py7Var.setMinValue(1);
        py7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, wf wfVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final py7 py7Var = new py7(context, null);
        final py7 py7Var2 = new py7(context, null);
        final py7 py7Var3 = new py7(context, null);
        linearLayout.addView(py7Var2, j3f.l(0.3f, 0, -2));
        py7Var2.setOnScrollListener(new my7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                py7 py7Var4 = py7Var3;
                py7 py7Var5 = py7Var;
                py7 py7Var6 = py7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            dk.d(py7Var6, py7Var5, py7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            dk.d(py7Var6, py7Var5, py7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            dk.d(py7Var6, py7Var5, py7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        py7Var.setMinValue(0);
        py7Var.setMaxValue(11);
        linearLayout.addView(py7Var, j3f.l(0.3f, 0, -2));
        py7Var.setFormatter(new e((byte) 22));
        py7Var.setOnValueChangedListener(new lg(py7Var2, py7Var, py7Var3, (byte) 0));
        py7Var.setOnScrollListener(new my7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                py7 py7Var4 = py7Var3;
                py7 py7Var5 = py7Var;
                py7 py7Var6 = py7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            dk.d(py7Var6, py7Var5, py7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            dk.d(py7Var6, py7Var5, py7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            dk.d(py7Var6, py7Var5, py7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        py7Var3.setMinValue(i + i7);
        py7Var3.setMaxValue(i2 + i7);
        py7Var3.setValue(i7 + i3);
        linearLayout.addView(py7Var3, j3f.l(0.4f, 0, -2));
        py7Var3.setOnValueChangedListener(new lg(py7Var2, py7Var, py7Var3, (byte) 1));
        py7Var3.setOnScrollListener(new my7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                py7 py7Var4 = py7Var3;
                py7 py7Var5 = py7Var;
                py7 py7Var6 = py7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            dk.d(py7Var6, py7Var5, py7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            dk.d(py7Var6, py7Var5, py7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            dk.d(py7Var6, py7Var5, py7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(py7Var2, py7Var, py7Var3);
        if (z) {
            d(py7Var2, py7Var, py7Var3);
        }
        if (i4 != -1) {
            py7Var2.setValue(i4);
            py7Var.setValue(i5);
            py7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(ii6.M0(2131745184, null), new mg(z, py7Var2, py7Var, py7Var3, wfVar));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, bk bkVar) {
        Object obj;
        int i;
        if (context == null) {
            return;
        }
        int v0 = eyb.v0(null, eyb.d5, false);
        int v02 = eyb.v0(null, eyb.b5, false);
        eyb.v0(null, eyb.sj, false);
        eyb.v0(null, eyb.wj, false);
        eyb.v0(null, eyb.y8, false);
        eyb.v0(null, eyb.A8, false);
        eyb.v0(null, eyb.c6, false);
        int v03 = eyb.v0(null, eyb.Bi, false);
        int v04 = eyb.v0(null, eyb.xi, false);
        int v05 = eyb.v0(null, eyb.zi, false);
        ckd ckdVar = new ckd(context, (ayb) null);
        Object obj2 = ckdVar.a;
        ((vy0) obj2).u0 = false;
        py7 py7Var = new py7(context, null);
        py7Var.setTextColor(v0);
        py7Var.setTextOffset(bm.M(10.0f));
        py7Var.setItemCount(5);
        py7 py7Var2 = new py7(context, null);
        py7Var2.setItemCount(5);
        py7Var2.setTextColor(v0);
        py7Var2.setTextOffset(-bm.M(10.0f));
        py7 py7Var3 = new py7(context, null);
        py7Var3.setItemCount(5);
        py7Var3.setTextColor(v0);
        py7Var3.setTextOffset(-bm.M(34.0f));
        ui uiVar = new ui(context, py7Var, py7Var2, py7Var3, (byte) 2);
        uiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        uiVar.addView(frameLayout, j3f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        uiVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        ac acVar = new ac(context, (byte) 2);
        linearLayout.addView(py7Var, j3f.l(0.5f, 0, 270));
        py7Var.setMinValue(0);
        py7Var.setMaxValue(365);
        py7Var.setWrapSelectorWheel(false);
        py7Var.setFormatter(new e((byte) 25));
        cf cfVar = new cf(py7Var, py7Var2, py7Var3, (byte) 1);
        py7Var.setOnValueChangedListener(cfVar);
        py7Var2.setMinValue(0);
        py7Var2.setMaxValue(23);
        linearLayout.addView(py7Var2, j3f.l(0.2f, 0, 270));
        py7Var2.setFormatter(new e((byte) 26));
        py7Var2.setOnValueChangedListener(cfVar);
        py7Var3.setMinValue(0);
        py7Var3.setMaxValue(59);
        py7Var3.setValue(0);
        py7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(py7Var3, j3f.l(0.3f, 0, 270));
        py7Var3.setOnValueChangedListener(cfVar);
        if (j > 0 && j != 2147483646) {
            long j2 = 1000 * j;
            obj = obj2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            i = v04;
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                py7Var3.setValue(calendar.get(12));
                py7Var2.setValue(calendar.get(11));
                py7Var.setValue(timeInMillis);
            }
        } else {
            obj = obj2;
            i = v04;
        }
        g(null, null, 0L, 0L, 0, py7Var, py7Var2, py7Var3);
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int M = bm.M(8.0f);
        acVar.setBackgroundDrawable(eyb.g0(M, M, M, M, i, v05, v05));
        acVar.setText(str2);
        uiVar.addView(acVar, j3f.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new rg(py7Var, py7Var2, py7Var3, calendar, bkVar, ckdVar, (byte) 0));
        vy0 vy0Var = (vy0) obj;
        vy0Var.N = uiVar;
        vy0Var.show();
        vy0Var.o0(v02);
        vy0Var.H(v02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.bb7 r51, final android.util.SparseArray[] r52, final defpackage.wa7 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.on1 r58, final defpackage.ayb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, bb7, android.util.SparseArray[], wa7, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, on1, ayb):void");
    }

    public static de z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = ii6.M0(2131748435, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131748436, null);
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        alertDialog$Builder.j(ii6.M0(2131748438, null), new ke(launchActivity, (byte) 2));
        return deVar;
    }
}
