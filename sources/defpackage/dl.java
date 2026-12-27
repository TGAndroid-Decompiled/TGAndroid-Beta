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
public abstract class dl {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static df A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder X2 = an.X2(qo6.M0(2131746869, null));
        df dfVar = alertDialog$Builder.a;
        dfVar.X = X2;
        int i = ord.F5;
        alertDialog$Builder.l(2131624140, 72, ord.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(qo6.M0(2131746865, null), new jg(activity, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        return dfVar;
    }

    public static df B(Activity activity, boolean z, TLRPC.User user, ts7 ts7Var, krd krdVar) {
        int i;
        int i2;
        int v0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {qo6.M0(2131745173, null), qo6.M0(2131745172, null), qo6.M0(2131745171, null), qo6.M0(2131745170, null)};
        LinearLayout m = kl4.m(activity, 1);
        m.setPadding(0, 0, 0, an.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(qo6.M0(2131748483, null));
        } else if (user != null) {
            textView.setText(qo6.a0(null, null, 2131748480, zfe.k(user, true)));
        } else {
            textView.setText(qo6.M0(2131748481, null));
        }
        qsd.X(textView, ord.d5, krdVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (qo6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        m.addView(textView, tzg.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            yj9 yj9Var = new yj9(activity, krdVar);
            yj9Var.d = (byte) 42;
            yj9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            yj9Var.setTag(Integer.valueOf(i5));
            a(yj9Var, ord.a7, ord.y5, krdVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            yj9Var.b(str, z2);
            m.addView(yj9Var);
            yj9Var.setOnClickListener(new hh(iArr, m));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        df dfVar = alertDialog$Builder.a;
        if (z) {
            dfVar.V = qo6.M0(2131748482, null);
        } else {
            int i6 = ord.F5;
            if (krdVar != null) {
                v0 = krdVar.f(i6);
            } else {
                v0 = ord.v0(null, i6, false);
            }
            dfVar.f0 = new fxa(activity, 0);
            dfVar.g0 = v0;
            dfVar.h0 = -1;
            if (krdVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(qo6.M0(2131745015, null), new n(iArr, ts7Var, (byte) 7));
        alertDialog$Builder.h(qo6.M0(2131752532, null), null);
        return dfVar;
    }

    public static d01 C(final long j, final long j2, final krd krdVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        d01 j3 = g19.j(eVar.getParentActivity(), false, 1, krdVar);
        j3.R = qo6.M0(2131747489, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {qo6.a0("MuteFor", null, 2131747946, qo6.G(1, "Hours", new Object[0])), qo6.a0("MuteFor", null, 2131747946, qo6.G(8, "Hours", new Object[0])), qo6.a0("MuteFor", null, 2131747946, qo6.G(2, "Days", new Object[0])), qo6.M0(2131747947, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                int i2;
                if (i == 0) {
                    i2 = 0;
                } else {
                    int i3 = 1;
                    if (i != 1) {
                        i3 = 2;
                        if (i != 2) {
                            i3 = 3;
                        }
                    }
                    i2 = i3;
                }
                c58.n(mfe.w0).T(j, i2, j2);
                e eVar2 = eVar;
                if (x51.a(eVar2)) {
                    x51.z(eVar2, i2, 0, krdVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, krd krdVar, bl blVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = ord.d5;
        if (krdVar != null) {
            v0 = krdVar.f(i);
            v02 = krdVar.f(ord.b5);
            krdVar.f(ord.sj);
            krdVar.f(ord.wj);
            krdVar.f(ord.y8);
            krdVar.f(ord.A8);
            krdVar.f(ord.c6);
            v03 = krdVar.f(ord.Bi);
            v04 = krdVar.f(ord.xi);
            v05 = krdVar.f(ord.zi);
        } else {
            v0 = ord.v0(null, i, false);
            v02 = ord.v0(null, ord.b5, false);
            ord.v0(null, ord.sj, false);
            ord.v0(null, ord.wj, false);
            ord.v0(null, ord.y8, false);
            ord.v0(null, ord.A8, false);
            ord.v0(null, ord.c6, false);
            v03 = ord.v0(null, ord.Bi, false);
            v04 = ord.v0(null, ord.xi, false);
            v05 = ord.v0(null, ord.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        mgf mgfVar = new mgf(context, krdVar);
        Object obj = mgfVar.b;
        ((d01) obj).x0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        qk qkVar = new qk(context, krdVar, iArr);
        qkVar.setMinValue(0);
        qkVar.setMaxValue(20);
        qkVar.setTextColor(v0);
        qkVar.setValue(0);
        qkVar.setFormatter(new ji(iArr, (byte) 1));
        lk lkVar = new lk(context, qkVar, (byte) 1);
        lkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        lkVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131747944, null));
        textView.setTextColor(v0);
        sw2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        lkVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(qkVar, tzg.l(1.0f, 0, 270));
        qkVar.setOnValueChangedListener(new vh((byte) 19));
        acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(an.o());
        int M = an.M(8.0f);
        acVar.setBackgroundDrawable(ord.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(qo6.M0(2131753820, null));
        lkVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new wh(iArr, qkVar, blVar, mgfVar, (byte) 2));
        d01 d01Var = (d01) obj;
        d01Var.Q = lkVar;
        d01Var.show();
        d01Var.p0(v02);
        d01Var.E(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        HashMap hashMap = new HashMap();
        int i = ord.F5;
        hashMap.put("info1", Integer.valueOf(ord.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(ord.v0(null, i, false)));
        alertDialog$Builder.l(2131624128, 52, ord.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        dfVar.a0 = true;
        alertDialog$Builder.j(qo6.M0(2131751964, null), null);
        dfVar.X = str2;
        return alertDialog$Builder;
    }

    public static df F(Activity activity, long j, final long j2, int i, final Runnable runnable, krd krdVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = kq7.w1(mfe.w0).c4;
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
            charSequenceArr = new String[]{qo6.M0(2131747445, null), qo6.M0(2131747447, null), qo6.M0(2131747446, null), qo6.M0(2131747448, null), qo6.M0(2131747444, null)};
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
                charSequenceArr2[0] = qo6.M0(2131747447, null);
                charSequenceArr2[1] = qo6.M0(2131747446, null);
                charSequenceArr2[c] = qo6.M0(2131747448, null);
                charSequenceArr2[3] = qo6.M0(2131747444, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = qo6.M0(2131747447, null);
            charSequenceArr22[1] = qo6.M0(2131747446, null);
            charSequenceArr22[c] = qo6.M0(2131747448, null);
            charSequenceArr22[3] = qo6.M0(2131747444, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = kl4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, krdVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            yj9 yj9Var = new yj9(activity, krdVar);
            yj9Var.setPadding(an.M(4.0f), i7, an.M(4.0f), i7);
            yj9Var.setTag(Integer.valueOf(i8));
            a(yj9Var, ord.a7, ord.y5, krdVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            yj9Var.b(charSequence, z);
            m.addView(yj9Var);
            yj9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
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
                        c58.n(mfe.w0).f(j4, j2);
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
                        c58.n(mfe.w0).g(i13);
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
        String M0 = qo6.M0(2131747471, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(qo6.M0(2131752532, null), null);
        return dfVar;
    }

    public static void G(int i, long j, ua3 ua3Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            hi hiVar = new hi(i, j, ua3Var, context, photo);
            d01 d01Var = new d01(1, (krd) ua3Var, context, true);
            d01Var.D();
            d01Var.R = qo6.M0(2131745774, null);
            d01Var.S = true;
            ii iiVar = new ii(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, ua3Var, hiVar, (byte) 0);
            d01Var.O = new CharSequence[]{qo6.M0(2131745783, null), qo6.M0(2131745789, null), qo6.M0(2131745782, null), qo6.M0(2131745791, null), qo6.M0(2131745788, null), qo6.M0(2131745786, null), qo6.M0(2131745785, null), qo6.M0(2131745787, null)};
            d01Var.P = new int[]{2131232110, 2131232350, 2131232353, 2131232083, 2131232349, 2131232352, 2131232354, 2131232351};
            d01Var.N = iiVar;
            d01Var.show();
        }
    }

    public static mgf H(final Context context, final long j, long j2, int i, boolean z, final bl blVar, Runnable runnable, al alVar, krd krdVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        uj ujVar;
        ViewGroup viewGroup2;
        boolean[] zArr;
        t7 t7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        dm7 dm7Var;
        int[] iArr2;
        final xj xjVar;
        t7 t7Var2;
        int i2;
        View view;
        int i3;
        String[] strArr2;
        qj9 qj9Var;
        dm7 dm7Var2;
        ?? r4;
        int i4;
        final d01 d01Var;
        TLRPC.User b2;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = mfe.h(mfe.w0).e();
        final mgf mgfVar = new mgf(context, krdVar);
        Object obj2 = mgfVar.b;
        ((d01) obj2).x0 = false;
        final c68 c68Var = new c68(context, krdVar);
        int i5 = alVar.a;
        int i6 = alVar.c;
        int i7 = alVar.b;
        c68Var.setTextColor(i5);
        c68Var.setTextOffset(an.M(10.0f));
        c68Var.setItemCount(5);
        final ?? c68Var2 = new c68(context, krdVar);
        c68Var2.setWrapSelectorWheel(true);
        c68Var2.setAllItemsCount(24);
        c68Var2.setItemCount(5);
        c68Var2.setTextColor(i5);
        c68Var2.setTextOffset(-an.M(10.0f));
        final ?? c68Var3 = new c68(context, krdVar);
        c68Var3.setWrapSelectorWheel(true);
        c68Var3.setAllItemsCount(60);
        c68Var3.setItemCount(5);
        c68Var3.setTextColor(i5);
        c68Var3.setTextOffset(-an.M(34.0f));
        ViewGroup frameLayout2 = new FrameLayout(context);
        uj ujVar2 = new uj(context, c68Var, c68Var2, c68Var3, (byte) 1);
        ujVar2.setClipToPadding(false);
        ujVar2.setClipChildren(false);
        ujVar2.setOrientation(1);
        frameLayout2.addView(ujVar2, tzg.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        ujVar2.addView(frameLayout4, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(qo6.M0(2131745070, null));
        } else {
            r22 = 0;
            textView.setText(qo6.M0(2131745421, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        frameLayout4.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!dm3.D(j) || j == e || (b2 = kq7.w1(mfe.w0).b2(Long.valueOf(j))) == null || b2.bot || (userStatus = b2.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            ujVar = ujVar2;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = zfe.k(b2, true);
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
            ujVar = ujVar2;
            c = 2;
            zArr = zArr2;
            j3 = e;
            ViewGroup viewGroup3 = frameLayout4;
            t7Var = new t7(context, null, 0, alVar.a, false, krdVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231253);
            t7Var.setBackground(ord.d0(i6, 1, -1));
            viewGroup3.addView(t7Var, tzg.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, qo6.a0(null, null, 2131745412, str));
            t7Var.setContentDescription(qo6.M0(2131754834, null));
            viewGroup2 = viewGroup3;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, alVar, (byte) 13));
            t7Var.setDelegate(new dg(blVar, zArr, mgfVar, (byte) 0));
        }
        ?? imageView = new ImageView(context2);
        qj9 qj9Var2 = new qj9(2131624129, an.M(24.0f), an.M(24.0f), true, null);
        qj9Var2.F(true);
        qj9Var2.h = true;
        qj9Var2.start();
        qj9Var2.I(40);
        qj9Var2.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(qj9Var2);
        imageView.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(ord.d0(i6, 1, -1));
        viewGroup2.addView(imageView, tzg.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(c68Var, tzg.l(0.5f, 0, 270));
        c68Var.setMinValue(0);
        c68Var.setMaxValue(365);
        c68Var.setWrapSelectorWheel(false);
        c68Var.setFormatter(new le3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        a68 a68Var = new a68() {
            @Override
            public final void f(c68 c68Var4, int i8) {
                int i9;
                if (j4 == j) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                dl.g(ac.this, null, 0L, 0L, i9, c68Var, c68Var2, c68Var3);
            }
        };
        c68Var.setOnValueChangedListener(a68Var);
        c68Var2.setMinValue(0);
        c68Var2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(c68Var2, tzg.l(0.2f, 0, 270));
        c68Var2.setFormatter(new le3((byte) 21));
        c68Var2.setOnValueChangedListener(a68Var);
        c68Var3.setMinValue(0);
        c68Var3.setMaxValue(59);
        c68Var3.setValue(0);
        c68Var3.setFormatter(new le3((byte) 22));
        linearLayout.addView(c68Var3, tzg.l(0.3f, 0, 270));
        c68Var3.setOnValueChangedListener(a68Var);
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
                c68Var3.setValue(calendar.get(12));
                c68Var2.setValue(calendar.get(11));
                c68Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, c68Var, c68Var2, c68Var3);
        if (ConnectionsManager.getInstance(mfe.w0).isTestBackend()) {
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
            strArr[0] = qo6.M0(2131748139, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = qo6.M0(2131748141, null);
            strArr[4] = qo6.M0(2131748138, null);
            strArr[5] = qo6.M0(2131748142, null);
            strArr[6] = qo6.M0(2131748140, null);
            strArr[7] = qo6.M0(2131748144, null);
            strArr[8] = qo6.M0(2131748143, null);
            strArr[9] = qo6.M0(2131748137, null);
            dm7Var = null;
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
            dm7Var = null;
            strArr[0] = qo6.M0(2131748139, null);
            strArr[1] = qo6.M0(2131748141, null);
            strArr[c2] = qo6.M0(2131748138, null);
            strArr[3] = qo6.M0(2131748142, null);
            strArr[4] = qo6.M0(2131748140, null);
            strArr[5] = qo6.M0(2131748144, null);
            strArr[6] = qo6.M0(2131748143, null);
            strArr[7] = qo6.M0(2131748137, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            xjVar = c68Var2;
            t7Var2 = t7Var3;
            i2 = i7;
            view = imageView;
            i3 = 0;
            strArr2 = strArr3;
            qj9Var = qj9Var2;
            dm7Var2 = dm7Var;
            r4 = dm7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = ord.s(i2, ord.q1(0.075f, i5));
            int[] iArr4 = iArr;
            int q1 = ord.q1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
            int M = an.M(14.0f);
            int s2 = ord.s(s, q1);
            textView2.setBackground(ord.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            xjVar = c68Var2;
            i3 = 0;
            t7Var2 = t7Var3;
            view = imageView;
            qj9Var = qj9Var2;
            dm7Var2 = new dm7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            dm7Var2.run();
            frameLayout5.addView(textView2, tzg.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ujVar.addView(frameLayout5, tzg.o(-1, -2));
            dm7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(an.M(34.0f), i3, an.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(alVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(an.o());
        int i8 = alVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(grd.e(i8, fArr));
        ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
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
                c68 c68Var4 = c68Var;
                xj xjVar2 = xjVar;
                yj yjVar = c68Var3;
                boolean g = dl.g(null, null, 0L, 0L, i10, c68Var4, xjVar2, yjVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, c68Var4.getValue());
                calendar4.set(11, xjVar2.getValue());
                calendar4.set(12, yjVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z3 = zArr3[0];
                blVar.D((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z3);
                ((d01) mgfVar.b).z0.run();
            }
        });
        d01 d01Var2 = (d01) obj3;
        d01Var2.Q = viewGroup;
        d01Var2.show();
        d01Var2.setOnDismissListener(new qh(runnable, zArr4));
        d01Var2.p0(i9);
        d01Var2.E(i9);
        if (dm7Var != null) {
            i4 = 1;
            d01Var = d01Var2;
            dm7Var.setOnClickListener(new si(frameLayout, krdVar, d01Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, dm7Var2));
        } else {
            i4 = 1;
            d01Var = d01Var2;
        }
        final ns5[] ns5VarArr = new ns5[i4];
        final t7 t7Var4 = t7Var2;
        final qj9 qj9Var3 = qj9Var;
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
                qj9 qj9Var4 = qj9Var3;
                int i15 = qj9Var4.e0;
                if (!z3) {
                    if (i15 >= 40) {
                        qj9Var4.I(0);
                    }
                    qj9Var4.L(40);
                    qj9Var4.start();
                } else {
                    if (i15 < 40) {
                        qj9Var4.I(40);
                    }
                    qj9Var4.L(80);
                    qj9Var4.start();
                }
                ns5[] ns5VarArr2 = ns5VarArr;
                ns5 ns5Var = ns5VarArr2[0];
                if (ns5Var != null) {
                    ns5Var.f(true);
                    ns5VarArr2[0] = null;
                }
                kq7 w1 = kq7.w1(mfe.w0);
                long j6 = j;
                TLRPC.User b22 = w1.b2(Long.valueOf(j6));
                TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-j6));
                ns5 ns5Var2 = new ns5(context, 3);
                ns5VarArr2[0] = ns5Var2;
                ns5Var2.t();
                ns5Var2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                ns5Var2.s(20.0f);
                ns5Var2.u(an.M(12.0f), an.M(4.0f), ord.q1(0.25f, -16777216));
                if (yg2.V(O0)) {
                    if (zArr5[0]) {
                        i14 = 2131745416;
                    } else {
                        i14 = 2131745420;
                    }
                    M0 = qo6.M0(i14, null);
                } else if (O0 == null && b22 != null) {
                    if (j6 == j4) {
                        if (zArr5[0]) {
                            i12 = 2131745413;
                        } else {
                            i12 = 2131745417;
                        }
                        M0 = qo6.M0(i12, null);
                    } else {
                        if (zArr5[0]) {
                            i11 = 2131745415;
                        } else {
                            i11 = 2131745419;
                        }
                        M0 = qo6.a0(null, null, i11, zfe.l(b22));
                    }
                } else {
                    if (zArr5[0]) {
                        i10 = 2131745414;
                    } else {
                        i10 = 2131745418;
                    }
                    M0 = qo6.M0(i10, null);
                }
                ns5Var2.v(M0);
                ns5Var2.d = 5000L;
                if (t7Var4 != null) {
                    i13 = 42;
                } else {
                    i13 = -8;
                }
                ns5Var2.p(1.0f, -(i13 + 20));
                ns5Var2.u0 = new oi(ns5Var2, (byte) 0);
                d01 d01Var3 = d01Var;
                d01Var3.b.setClipToPadding(false);
                d01Var3.b.setClipChildren(false);
                d01Var3.b.addView(ns5Var2, tzg.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ns5Var2.y();
            }
        });
        return mgfVar;
    }

    public static mgf I(Context context, long j, bl blVar, krd krdVar) {
        return H(context, j, -1L, 0, false, blVar, null, new al(krdVar), krdVar);
    }

    public static void J(Context context, long j, bl blVar) {
        H(context, j, -1L, 0, false, blVar, null, new al(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, krd krdVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        if (str == null) {
            str = qo6.M0(2131689472, null);
        }
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new pf(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static df M(Context context, krd krdVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = charSequence;
        alertDialog$Builder.j(str2, new pf(runnable, (byte) 4));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        return dfVar;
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
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, krd krdVar, ys7 ys7Var) {
        View view;
        Activity X = an.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        df[] dfVarArr = new df[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = ord.d5;
        qsd.X(editTextBoldCursor, i2, krdVar);
        qsd.D(editTextBoldCursor, ord.Gi, krdVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(an.M(16.0f), an.M(11.0f), an.M(16.0f), an.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(ord.k6, krdVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new vg(editTextBoldCursor, i, ys7Var, dfVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new ak(i, editTextBoldCursor));
        ShapeDrawable Z = ord.Z(an.M(22.0f), ord.q1(0.06f, ord.u0(i2, krdVar)));
        msd K = qsd.K(0.06f, i2);
        editTextBoldCursor.setBackground(Z);
        qsd.j(editTextBoldCursor, Z, K, null, krdVar);
        LinearLayout j = de9.j(context, 1);
        j.addView((View) editTextBoldCursor, tzg.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        dfVar.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new wg((Object) editTextBoldCursor, i, ys7Var, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new le3((byte) 20));
        dfVarArr[0] = dfVar;
        if (eVar != null) {
            an.Z2(X, eVar.getClassGuid());
        }
        df dfVar2 = dfVarArr[0];
        dfVar2.n0 = false;
        dfVar2.setOnDismissListener(new xg(editTextBoldCursor, eVar, X, (byte) 0));
        dfVarArr[0].setOnShowListener(new yg(editTextBoldCursor, (byte) 0));
        dfVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, krd krdVar, ys7 ys7Var) {
        O(context, eVar, qo6.M0(2131744252, null), qo6.M0(2131744259, null), qo6.M0(2131744233, null), null, 12, qo6.M0(2131751676, null), krdVar, ys7Var);
    }

    public static mgf Q(Context context, long j, final bl blVar, krd krdVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int v0 = ord.v0(null, ord.d5, false);
        int v02 = ord.v0(null, ord.b5, false);
        ord.v0(null, ord.sj, false);
        ord.v0(null, ord.wj, false);
        ord.v0(null, ord.y8, false);
        ord.v0(null, ord.A8, false);
        int i7 = ord.c6;
        ord.v0(null, i7, false);
        int v03 = ord.v0(null, ord.Bi, false);
        int v04 = ord.v0(null, ord.xi, false);
        ord.v0(null, ord.zi, false);
        if (context == null) {
            return null;
        }
        final mgf mgfVar = new mgf(context, krdVar);
        Object obj = mgfVar.b;
        ((d01) obj).x0 = false;
        final c68 c68Var = new c68(context, krdVar);
        c68Var.setTextColor(v0);
        c68Var.setTextOffset(an.M(10.0f));
        c68Var.setItemCount(5);
        final ?? c68Var2 = new c68(context, krdVar);
        c68Var2.setWrapSelectorWheel(true);
        c68Var2.setAllItemsCount(24);
        c68Var2.setItemCount(5);
        c68Var2.setTextColor(v0);
        c68Var2.setTextOffset(-an.M(10.0f));
        final ?? c68Var3 = new c68(context, krdVar);
        c68Var3.setWrapSelectorWheel(true);
        c68Var3.setAllItemsCount(60);
        c68Var3.setItemCount(5);
        c68Var3.setTextColor(v0);
        c68Var3.setTextOffset(-an.M(34.0f));
        uj ujVar = new uj(context, c68Var, c68Var2, c68Var3, (byte) 7);
        ujVar.setOrientation(1);
        LinearLayout j2 = de9.j(context, 1);
        ujVar.addView(j2, tzg.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743823;
        } else {
            i2 = 2131746659;
        }
        textView.setText(qo6.M0(i2, null));
        textView.setTextColor(v0);
        sw2.t(textView, 1, 20.0f);
        j2.addView(textView, tzg.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        qsd.X(textView2, ord.t6, krdVar);
        sw2.q(14.0f, 1, 2131746658, textView2, null);
        j2.addView(textView2, tzg.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        fx2 fx2Var = kq7.w1(mfe.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = fx2Var.g(timeUnit) << 1;
        final long g2 = kq7.w1(mfe.w0).r4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(c68Var, tzg.l(0.5f, 0, 270));
        c68Var.setMinValue(0);
        c68Var.setMaxValue(365);
        c68Var.setWrapSelectorWheel(false);
        c68Var.setFormatter(new uf(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        a68 a68Var = new a68() {
            @Override
            public final void f(c68 c68Var4, int i9) {
                dl.g(ac.this, null, g, g2, i3, c68Var, c68Var2, c68Var3);
            }
        };
        c68Var.setOnValueChangedListener(a68Var);
        c68Var2.setMinValue(0);
        c68Var2.setMaxValue(23);
        linearLayout.addView((View) c68Var2, tzg.l(0.2f, 0, 270));
        c68Var2.setFormatter(new le3((byte) 24));
        c68Var2.setOnValueChangedListener(a68Var);
        c68Var3.setMinValue(0);
        c68Var3.setMaxValue(59);
        c68Var3.setValue(0);
        c68Var3.setFormatter(new le3((byte) 25));
        linearLayout.addView((View) c68Var3, tzg.l(0.3f, 0, 270));
        c68Var3.setOnValueChangedListener(a68Var);
        if (j > 0 && j != 2147483646) {
            long j3 = 1000 * j;
            i4 = v02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                c68Var3.setValue(calendar.get(12));
                c68Var2.setValue(calendar.get(11));
                c68Var.setValue(timeInMillis);
            }
        } else {
            i4 = v02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i3, c68Var, c68Var2, c68Var3);
        acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(an.o());
        acVar.setBackground(grd.e(v04, 8.0f));
        ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i9;
                c68 c68Var4 = c68Var;
                vk vkVar = c68Var2;
                wk wkVar = c68Var3;
                boolean g3 = dl.g(null, null, j4, j5, b, c68Var4, vkVar, wkVar);
                long epochMilli = LocalDate.now().plusDays(c68Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, vkVar.getValue());
                calendar2.set(12, wkVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                blVar.D((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((d01) mgfVar.b).z0.run();
            }
        });
        m6h.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        acVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748105;
        } else {
            i6 = 2131746656;
        }
        acVar2.setText(qo6.M0(i6, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = an.M(8.0f);
        int i10 = ord.X5;
        int v05 = ord.v0(null, i10, false);
        int v06 = ord.v0(null, i5, false);
        e4a h0 = ord.h0(M, M, M, M, v05, v06, v06);
        msd M2 = qsd.M(i10);
        msd M3 = qsd.M(i5);
        acVar2.setBackground(h0);
        qsd.j(acVar2, h0, M2, M3, null);
        ujVar.addView(acVar2, tzg.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, blVar, mgfVar, (byte) 3));
        m6h.b(acVar2, 0.02f, 1.2f);
        d01 d01Var = (d01) obj;
        d01Var.Q = ujVar;
        d01Var.show();
        d01Var.setOnDismissListener(new h5(zArr));
        d01Var.p0(i4);
        d01Var.E(i4);
        return mgfVar;
    }

    public static df R(e eVar, krd krdVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        pj6 pj6Var = new pj6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(qo6.M0(2131753938, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new pk(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        pj6Var.setText(spannableString);
        pj6Var.setTextSize(1, 16.0f);
        qsd.G(pj6Var, ord.e5, krdVar);
        qsd.C(pj6Var, ord.f5, krdVar);
        pj6Var.setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
        pj6Var.setMovementMethod(new wm((byte) 0));
        qsd.X(pj6Var, ord.d5, krdVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, eVar.getParentActivity());
        alertDialog$Builder.n(pj6Var);
        String M0 = qo6.M0(2131753939, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.j(qo6.M0(2131753937, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        return dfVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, krd krdVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        alertDialog$Builder.a.V = qo6.M0(2131748226, null);
        c68 c68Var = new c68(context, null);
        c68Var.setMinValue(0);
        c68Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            c68Var.setValue(i);
        } else if (i == 30) {
            c68Var.setValue(16);
        } else if (i == 60) {
            c68Var.setValue(17);
        } else if (i == 3600) {
            c68Var.setValue(18);
        } else if (i == 86400) {
            c68Var.setValue(19);
        } else if (i == 604800) {
            c68Var.setValue(20);
        } else if (i == 0) {
            c68Var.setValue(0);
        }
        c68Var.setFormatter(new vh((byte) 9));
        alertDialog$Builder.n(c68Var);
        alertDialog$Builder.g(qo6.M0(2131751277, null), new n(encryptedChat, c68Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, nrd nrdVar, mrd mrdVar) {
        mrd mrdVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        qsd.F(editTextBoldCursor, ord.o5, ord.p5, ord.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = qo6.M0(2131747892, null);
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        char c = '\b';
        alertDialog$Builder.j(qo6.M0(2131751676, null), new oga((byte) 8));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(an.X2(qo6.M0(2131751037, null)));
        } else {
            textView.setText(qo6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(an.M(23.0f), an.M(12.0f), an.M(23.0f), an.M(6.0f));
        int i3 = ord.d5;
        qsd.X(textView, i3, null);
        linearLayout.addView(textView, tzg.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        qsd.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(ord.A6, null);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, tzg.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new gj((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        w50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        w50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        w50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        w50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        w50.s(16711680, hashMap, "Red", 16711807, "Rose");
        w50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        w50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        w50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        w50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        w50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        w50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        w50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        w50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        w50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        w50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        w50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        w50.s(65280, hashMap, "Green", 43115, "Jade");
        w50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        w50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        w50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        w50.s(255, hashMap, "Blue", 18347, "Cobalt");
        w50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        w50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        w50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        w50.s(7788522, hashMap, "Sky", 32896, "Teal");
        w50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        w50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        w50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        w50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        w50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        w50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        w50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        w50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        w50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        w50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        w50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        w50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        w50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        w50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        w50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        w50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        w50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        w50.s(16777215, hashMap, "White", 8421504, "Gray");
        w50.s(0, hashMap, "Black", 15266260, "Chrome");
        w50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        w50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        w50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        w50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        w50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (mrdVar == null) {
            mrdVar2 = ord.B0().i(false);
        } else {
            mrdVar2 = mrdVar;
        }
        if (mrdVar2 == null || (i2 = mrdVar2.c) == 0) {
            i2 = an.q(ord.q0())[0];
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
            char c2 = c;
            int i7 = ((green2 << 2) * green2) + ((((i5 + 512) * i6) * i6) >> 8) + ((((767 - i5) * blue2) * blue2) >> 8);
            if (i7 < i4) {
                str2 = (String) entry.getValue();
                i4 = i7;
            }
            c = c2;
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = qz6.p((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        yg ygVar = new yg(editTextBoldCursor, (byte) 2);
        df dfVar = alertDialog$Builder.a;
        dfVar.setOnShowListener(ygVar);
        eVar.showDialog(dfVar);
        editTextBoldCursor.requestFocus();
        dfVar.d(-1).setOnClickListener(new hj(eVar, editTextBoldCursor, mrdVar, nrdVar, dfVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, qhe qheVar) {
        if (activity == null) {
            return;
        }
        int v0 = ord.v0(null, ord.d5, false);
        int v02 = ord.v0(null, ord.b5, false);
        ord.v0(null, ord.sj, false);
        ord.v0(null, ord.wj, false);
        ord.v0(null, ord.y8, false);
        ord.v0(null, ord.A8, false);
        ord.v0(null, ord.c6, false);
        ord.v0(null, ord.Bi, false);
        ord.v0(null, ord.xi, false);
        ord.v0(null, ord.zi, false);
        d01 j = g19.j(activity, false, 1, null);
        j.x0 = false;
        ?? c68Var = new c68(activity, null);
        uj ujVar = new uj(activity, c68Var);
        ujVar.setOrientation(0);
        ujVar.setWeightSum(1.0f);
        c68Var.setAllItemsCount(24);
        c68Var.setItemCount(5);
        c68Var.setTextColor(v0);
        c68Var.setGravity(5);
        c68Var.setTextOffset(-an.M(12.0f));
        ?? c68Var2 = new c68(activity, null);
        c68Var2.setWrapSelectorWheel(true);
        c68Var2.setAllItemsCount(60);
        c68Var2.setItemCount(5);
        c68Var2.setTextColor(v0);
        c68Var2.setGravity(3);
        c68Var2.setTextOffset(an.M(12.0f));
        final di diVar = new di(i2, i3, (tj) c68Var, (vj) c68Var2, i, ujVar);
        ujVar.addView((View) c68Var, tzg.l(0.5f, 0, 270));
        c68Var.setFormatter(new vh((byte) 10));
        c68Var.setOnValueChangedListener(new a68() {
            @Override
            public final void f(c68 c68Var3, int i4) {
                byte b = r2;
                di diVar2 = diVar;
                switch (b) {
                    case 0:
                        diVar2.a(Boolean.TRUE);
                        return;
                    default:
                        diVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        ujVar.addView((View) c68Var2, tzg.l(0.5f, 0, 270));
        c68Var2.setFormatter(new vh((byte) 11));
        c68Var2.setOnValueChangedListener(new a68() {
            @Override
            public final void f(c68 c68Var3, int i4) {
                byte b = r2;
                di diVar2 = diVar;
                switch (b) {
                    case 0:
                        diVar2.a(Boolean.TRUE);
                        return;
                    default:
                        diVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        diVar.a(Boolean.FALSE);
        wj wjVar = new wj(activity, c68Var, c68Var2);
        wjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        wjVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        wjVar.addView(ujVar, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        z71 z71Var = new z71(null, activity, true);
        z71Var.setRoundRadius(24);
        z71Var.i(qo6.M0(2131745228, null), false, true);
        z71Var.setOnClickListener(new g5(r1, (byte) 1));
        wjVar.addView(z71Var, tzg.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = wjVar;
        j.show();
        j.setOnDismissListener(new xg(qheVar, c68Var, c68Var2, (byte) 1));
        j.p0(v02);
        j.E(v02);
        d01[] d01VarArr = {j};
    }

    public static df V(Activity activity, final long j, final long j2, String str, final Runnable runnable, krd krdVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = kq7.w1(mfe.w0).c4;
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
            strArr = new String[]{qo6.M0(2131743062, null), qo6.M0(2131744922, null), qo6.M0(2131748362, null), qo6.M0(2131743061, null)};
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
            strArr = new String[]{qo6.M0(2131743061, null), qo6.M0(2131743062, null), qo6.M0(2131744922, null), qo6.M0(2131748362, null), qo6.M0(2131747386, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = kl4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            yj9 yj9Var = new yj9(activity, krdVar);
            yj9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            yj9Var.setTag(Integer.valueOf(i3));
            a(yj9Var, ord.a7, ord.y5, krdVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            yj9Var.b(str3, z);
            m.addView(yj9Var);
            yj9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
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
                        c58.n(mfe.w0).f(j3, j2);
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
                            c58.n(mfe.w0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            c58.n(mfe.w0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = mfe.w0;
                            if (equals) {
                                c58.n(i7).g(4);
                            } else {
                                c58.n(i7).g(1);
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
        String M0 = qo6.M0(2131743063, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(qo6.M0(2131752532, null), null);
        return dfVar;
    }

    public static df W(Context context, krd krdVar, String[] strArr, int i, String str, String str2, gy2 gy2Var) {
        krd krdVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    krdVar2 = krdVar;
                    z = true;
                    break;
                }
            }
        }
        krdVar2 = krdVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, context);
        int i3 = ord.F5;
        alertDialog$Builder.l(i, 72, ord.v0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder X2 = an.X2(str);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = X2;
        if (z) {
            i2 = 2131746865;
        } else {
            i2 = 2131752852;
        }
        alertDialog$Builder.j(qo6.M0(i2, null), new uh(z, context, atomicBoolean, gy2Var, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131752847, null), new n(atomicBoolean, gy2Var, (byte) 6));
        dfVar.setOnDismissListener(new bh(atomicBoolean, gy2Var, (byte) 1));
        return dfVar;
    }

    public static void X(int i, long j, int i2, qhe qheVar) {
        Y(i, j, i2, qheVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.qhe r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.Y(int, long, int, qhe, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, qhe qheVar) {
        krd ua3Var;
        krd krdVar;
        if (arrayList.isEmpty()) {
            qheVar.a(new HashMap());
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
            long Q1 = kq7.w1(i).Q1(longValue);
            if (Q1 <= j && longValue > j) {
                Q1 = dm3.j(kq7.w1(i).T2(longValue));
            }
            hashMap.put(l, Long.valueOf(Q1));
            j2 += Q1;
            long j3 = j;
            sgb.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (Q1 > j3 ? 1 : (Q1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && kq7.w1(i).d4.getLong(g19.n(longValue, "ask_paid_message_", "_price"), j3) < Q1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = an.v0();
            e T = LaunchActivity.T();
            if (!PhotoViewer.s0().W0()) {
                if (T != null) {
                    if (!T.hasShownSheet()) {
                        ua3Var = T.getResourceProvider();
                        krdVar = ua3Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) an.X2(qo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, qo6.M0(2131748193, null), spannableStringBuilder, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gg(i, max, krdVar, qheVar, v0, arrayList, hashMap), krdVar, true);
                        return true;
                    }
                } else {
                    krdVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) an.X2(qo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, qo6.M0(2131748193, null), spannableStringBuilder2, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gg(i, max, krdVar, qheVar, v0, arrayList, hashMap), krdVar, true);
                    return true;
                }
            }
            ua3Var = new ua3();
            krdVar = ua3Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) an.X2(qo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, qo6.M0(2131748193, null), spannableStringBuilder22, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gg(i, max, krdVar, qheVar, v0, arrayList, hashMap), krdVar, true);
            return true;
        }
        qheVar.a(hashMap);
        return false;
    }

    public static void a(yj9 yj9Var, int i, int i2, krd krdVar) {
        for (int i3 = 0; i3 < yj9Var.getChildCount(); i3++) {
            View childAt = yj9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                qsd.O((RadioButton) childAt, i, i2, krdVar);
                return;
            }
        }
        yj9Var.a(ord.u0(i, krdVar), ord.u0(i2, krdVar));
    }

    public static boolean a0(int i, long j) {
        long Q1 = kq7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = dm3.j(kq7.w1(i).T2(j));
        }
        if (Q1 > 0 && Q1 > kq7.w1(i).d4.getLong(g19.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(c68 c68Var, c68 c68Var2, c68 c68Var3) {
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
        c68Var3.setMaxValue(i7);
        c68Var3.setMinValue(i4);
        int value = c68Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        c68Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        c68Var2.setMinValue(i2);
        int value2 = c68Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        c68Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        c68Var.setMinValue(i3);
    }

    public static void b0(cl clVar, df dfVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            an.x1(clVar);
            String obj = clVar.getText().toString();
            int i = ord.a;
            nrd nrdVar = new nrd();
            File h = a.h();
            nrdVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            nrdVar.a = obj;
            ord.e0 = ord.b1(ord.I.m0);
            nrdVar.I = mfe.w0;
            ord.w1(nrdVar, true, true, false);
            e38.e().k(e38.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), nrdVar);
            dfVar.dismiss();
            SharedPreferences g1 = kq7.g1();
            if (g1.getBoolean("themehint", false)) {
                return;
            }
            g1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), qo6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public static long c(z71 z71Var, c68 c68Var, c68 c68Var2, c68 c68Var3, c68 c68Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((c68Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (c68Var2.getValue() - 120) % 12);
        c68Var.setMinValue(1);
        c68Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = c68Var.getValue();
        int value3 = c68Var3.getValue();
        int value4 = c68Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (z71Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            z71Var.setText(qo6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static android.app.Dialog c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
    }

    public static void d(c68 c68Var, c68 c68Var2, c68 c68Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        c68Var3.setMinValue(i3);
        int value = c68Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        c68Var2.setMinValue(i);
        int value2 = c68Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        c68Var.setMinValue(i2);
    }

    public static void d0(Context context, krd krdVar, String str, TLRPC.WebPage webPage, final qhe qheVar, r92 r92Var) {
        final View view;
        Activity X = an.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final df[] dfVarArr = new df[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(2131746717, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131746718, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = ord.d5;
        qsd.X(editTextBoldCursor, i, krdVar);
        qsd.D(editTextBoldCursor, ord.Gi, krdVar);
        editTextBoldCursor.setHint(qo6.M0(2131746716, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(an.M(16.0f), an.M(13.0f), an.M(16.0f), an.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(ord.k6, krdVar);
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
                hk hkVar = hk.this;
                String trim = hkVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = dl.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    an.E3(hkVar);
                    return true;
                }
                qheVar.a(trim);
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable Z = ord.Z(an.M(22.0f), ord.q1(0.06f, ord.u0(i, krdVar)));
        msd K = qsd.K(0.06f, i);
        editTextBoldCursor.setBackground(Z);
        qsd.j(editTextBoldCursor, Z, K, null, krdVar);
        LinearLayout j = de9.j(context, 1);
        j.addView((View) editTextBoldCursor, tzg.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = g5f.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            g5f g5fVar = new g5f(context, krdVar);
            g5fVar.setWebPage(webPage);
            j.addView(g5fVar, tzg.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        dfVar.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
        alertDialog$Builder.j(qo6.M0(2131751277, null), new n(editTextBoldCursor, qheVar, (byte) 8));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new vh((byte) 8));
        if (r92Var != null) {
            alertDialog$Builder.h(qo6.M0(2131751521, null), new l0(r92Var, (byte) 16));
        }
        dfVarArr[0] = dfVar;
        dfVar.n0 = false;
        dfVar.setOnDismissListener(new n1(editTextBoldCursor, (byte) 2));
        dfVarArr[0].setOnShowListener(new ci(editTextBoldCursor, (byte) 0));
        dfVarArr[0].show();
        TextView textView = (TextView) dfVarArr[0].d(-3);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
    }

    public static void e(TextView textView, c68 c68Var, fk fkVar, gk gkVar) {
        String str;
        String str2;
        int value = c68Var.getValue();
        int value2 = fkVar.getValue();
        int value3 = gkVar.getValue();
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
            str = qo6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = qo6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = qo6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(qo6.a0(null, null, 2131746738, qo6.a0(null, null, 2131746737, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = qo6.M0(2131689472, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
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
                    dfVar.X = qo6.M0(2131748397, null);
                    break;
                case 1:
                    dfVar.X = qo6.M0(2131746156, null);
                    break;
                case 2:
                    dfVar.X = qo6.M0(2131751671, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        dfVar.X = qo6.M0(2131752195, null);
                        break;
                    } else {
                        dfVar.X = qo6.M0(2131749031, null);
                        break;
                    }
                case 4:
                    dfVar.X = qo6.M0(2131743177, null);
                    break;
                case 5:
                    dfVar.X = qo6.M0(2131747695, null);
                    alertDialog$Builder.g(qo6.M0(2131747965, null), new i6(eVar, (byte) 1));
                    break;
                case 6:
                    if (z) {
                        dfVar.X = qo6.M0(2131752193, null);
                        break;
                    } else {
                        dfVar.X = qo6.M0(2131749029, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof yyc) {
                        dfVar.X = qo6.M0(2131754357, null);
                        break;
                    } else {
                        dfVar.X = qo6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    dfVar.X = qo6.M0(2131742188, null);
                    break;
                case '\n':
                    dfVar.X = qo6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        dfVar.X = qo6.M0(2131752196, null);
                        break;
                    } else {
                        dfVar.X = qo6.M0(2131749032, null);
                        break;
                    }
                case 14:
                    if (z) {
                        dfVar.X = qo6.M0(2131752194, null);
                        break;
                    } else {
                        dfVar.X = qo6.M0(2131749030, null);
                        break;
                    }
                case 15:
                    dfVar.V = qo6.M0(2131752207, null);
                    if (tLObject instanceof ayc) {
                        dfVar.X = qo6.M0(2131752209, null);
                        break;
                    } else {
                        dfVar.X = qo6.M0(2131752208, null);
                        break;
                    }
                case 16:
                    dfVar.V = qo6.M0(2131752207, null);
                    dfVar.X = qo6.M0(2131743206, null);
                    break;
                case 17:
                    if (z) {
                        dfVar.X = qo6.M0(2131752192, null);
                        break;
                    } else {
                        dfVar.X = qo6.M0(2131749028, null);
                        break;
                    }
                case 18:
                    dfVar.X = qo6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        dfVar.X = qo6.M0(2131748753, null);
                        break;
                    } else if (z) {
                        dfVar.X = qo6.M0(2131748754, null);
                        break;
                    } else {
                        dfVar.X = qo6.M0(2131748751, null);
                        break;
                    }
                case 20:
                    dfVar.V = qo6.M0(2131742751, null);
                    dfVar.X = qo6.M0(2131742821, null);
                    break;
                default:
                    dfVar.X = qo6.M0(2131751028, null) + "\n" + tL_error.text;
                    break;
            }
            w50.v(null, 2131747396, alertDialog$Builder, null);
        }
    }

    public static void f(int i, TLRPC.Chat chat, kmc kmcVar) {
        TLRPC.User user;
        if (kmcVar != null && !kmcVar.missing_invitees.isEmpty() && chat != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<a6c> arrayList4 = kmcVar.missing_invitees;
            int size = arrayList4.size();
            int i2 = 0;
            while (i2 < size) {
                a6c a6cVar = arrayList4.get(i2);
                i2++;
                a6c a6cVar2 = a6cVar;
                if (kmcVar.updates != null) {
                    for (int i3 = 0; i3 < kmcVar.updates.users.size(); i3++) {
                        user = kmcVar.updates.users.get(i3);
                        if (user.id == a6cVar2.user_id) {
                            break;
                        }
                    }
                }
                user = null;
                if (user == null) {
                    user = kq7.w1(i).b2(Long.valueOf(a6cVar2.user_id));
                }
                if (user != null) {
                    arrayList.add(user);
                    if (a6cVar2.premium_required_for_pm) {
                        arrayList2.add(Long.valueOf(user.id));
                    }
                    if (a6cVar2.premium_would_allow_invite) {
                        arrayList3.add(Long.valueOf(user.id));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                an.i3(new tk7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static df f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, qhe qheVar, krd krdVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            qheVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        al2[] al2VarArr = new al2[1];
        boolean[] zArr = {false};
        ac acVar = new ac(activity, (byte) 10);
        e38.i(acVar);
        qsd.X(acVar, ord.d5, krdVar);
        acVar.setTextSize(1, 16.0f);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        acVar.setGravity(i | 48);
        acVar.setText(charSequence);
        mj mjVar = new mj(activity, al2VarArr, (byte) 1);
        df dfVar = alertDialog$Builder.a;
        dfVar.K = (byte) 6;
        alertDialog$Builder.n(mjVar);
        TextView textView = new TextView(activity);
        kl4.w(textView, ord.y8, krdVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        mjVar.addView(textView, tzg.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        mjVar.addView(acVar, tzg.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            al2 al2Var = new al2(1, krdVar, activity);
            al2VarArr[0] = al2Var;
            int i7 = ord.c6;
            e4a d0 = ord.d0(ord.u0(i7, krdVar), 7, an.M(12.0f));
            msd M2 = qsd.M(i7);
            al2Var.setBackground(d0);
            qsd.j(al2Var, d0, null, M2, krdVar);
            al2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) al2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (qo6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            al2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            al2VarArr[0].e(charSequence2, "", false, false, false);
            al2 al2Var2 = al2VarArr[0];
            if (qo6.a0) {
                i6 = an.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = an.M(12.0f);
            if (qo6.a0) {
                M = 0;
            } else {
                M = an.M(4.0f);
            }
            al2Var2.setPadding(i6, M3, M, an.M(12.0f));
            mjVar.addView(al2VarArr[0], tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            al2VarArr[0].setOnClickListener(new yf(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new zf((byte) 0, qheVar, zArr));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        if (z) {
            dfVar.Y0 = true;
        }
        dfVar.show();
        return dfVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, c68 c68Var, c68 c68Var2, c68 c68Var3) {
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
        int value = c68Var.getValue();
        int value2 = c68Var2.getValue();
        int value3 = c68Var3.getValue();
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
        c68Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            c68Var.setMaxValue(i3);
        }
        int value4 = c68Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        c68Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            c68Var2.setMaxValue(i10);
        }
        int value5 = c68Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        c68Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            c68Var3.setMaxValue(i9);
        }
        int value6 = c68Var3.getValue();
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
            textView.setText(qo6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = qo6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = qo6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = qo6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = qo6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(qo6.a0("VoipChannelScheduleInfo", null, 2131742908, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(qo6.a0("VoipGroupScheduleInfo", null, 2131742787, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.ts7 r37, defpackage.krd r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, ts7, krd):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat O0;
        if (dm3.y(j) && (O0 = kq7.w1(i).O0(Long.valueOf(-j))) != null && O0.slowmode_enabled && !yg2.N(O0)) {
            if (!z) {
                TLRPC.ChatFull P0 = kq7.w1(i).P0(O0.id);
                if (P0 == null) {
                    P0 = at7.b0(i).I0(O0.id, yg2.T(O0), new CountDownLatch(1), false, false, 0);
                }
                if (P0 != null && P0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, O0.title, qo6.M0(2131744829, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(rx1 rx1Var, vh7 vh7Var, long j, krd krdVar, ro1 ro1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (rx1Var.getParentActivity() != null && vh7Var != null) {
            k5 accountInstance = rx1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = kq7.w1(accountInstance.a).b2(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = kq7.w1(accountInstance.a).O0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, rx1Var.getParentActivity());
                df dfVar = alertDialog$Builder.a;
                dfVar.Q0 = false;
                dfVar.R = new n1(ro1Var, (byte) 3);
                dfVar.V = qo6.M0(2131753646, null);
                if (user != null) {
                    dfVar.X = an.X2(qo6.a0("BlockUserReplyAlert", null, 2131753640, zfe.k(user, true)));
                } else {
                    dfVar.X = an.X2(qo6.a0("BlockUserReplyAlert", null, 2131753640, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(rx1Var.getParentActivity());
                linearLayout.setOrientation(1);
                al2[] al2VarArr = {new al2(1, krdVar, rx1Var.getParentActivity())};
                al2VarArr[0].setBackgroundDrawable(ord.L0(false));
                al2VarArr[0].setTag(0);
                al2VarArr[0].e(qo6.M0(2131751425, null), "", true, false, false);
                al2 al2Var = al2VarArr[0];
                if (qo6.a0) {
                    M = an.M(16.0f);
                } else {
                    M = an.M(8.0f);
                }
                if (qo6.a0) {
                    M2 = an.M(8.0f);
                } else {
                    M2 = an.M(16.0f);
                }
                al2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(al2VarArr[0], tzg.o(-1, -2));
                al2VarArr[0].setOnClickListener(new eg(al2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(qo6.M0(2131753649, null), new ej(user, accountInstance, rx1Var, chat, vh7Var, al2VarArr, krdVar));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                rx1Var.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                }
            }
        }
    }

    public static df i(Activity activity, zk zkVar) {
        if (mfe.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        df dfVar = alertDialog$Builder.a;
        ge geVar = dfVar.M0;
        df[] dfVarArr = new df[1];
        LinearLayout m = kl4.m(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (mfe.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = mfe.h(i).f();
                je0 je0Var = l5Var.e;
                je0Var.q(f);
                l5Var.a.l(b03.m(0, f.first_name, f.last_name), false);
                vg0 vg0Var = l5Var.c;
                vg0Var.getImageReceiver().d = i;
                vg0Var.g(f, je0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                l5Var.setBackgroundDrawable(ord.L0(false));
                m.addView(l5Var, tzg.o(-1, 50));
                l5Var.setOnClickListener(new b0(dfVarArr, geVar, zkVar, (byte) 4));
            }
        }
        dfVar.V = qo6.M0(2131745227, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(qo6.M0(2131752532, null), null);
        dfVarArr[0] = dfVar;
        return dfVar;
    }

    public static void i0(Context context, int i, long j) {
        d01 h = de9.h(1, null, context, false);
        LinearLayout j2 = de9.j(context, 1);
        j2.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, tzg.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232805);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, tzg.e(-1, -1, 17));
        int M = an.M(80.0f);
        int i2 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.v0(null, i2, false));
        msd M2 = qsd.M(i2);
        frameLayout2.setBackground(I);
        qsd.j(frameLayout2, I, M2, null, null);
        frameLayout.addView(frameLayout2, tzg.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = ord.A6;
        kl4.w(textView, i3, null, 1, 20.0f);
        textView.setText(qo6.M0(2131752567, null));
        textView.setGravity(17);
        TextView l = de9.l(j2, textView, tzg.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        qsd.X(l, i3, null);
        l.setTextSize(1, 14.0f);
        de9.q(null, null, 2131752568, new Object[]{dm3.k(i, j)}, l);
        l.setGravity(17);
        j2.addView(l, tzg.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        z71 z71Var = new z71(null, context, true);
        z71Var.i(qo6.M0(2131752569, null), false, true);
        j2.addView(z71Var, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.Q = j2;
        z71Var.setOnClickListener(new dj(i, z71Var, h, j));
        h.D();
        h.show();
    }

    public static df j(Context context, krd krdVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(2131754196, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        int i = ord.F5;
        alertDialog$Builder.l(2131624136, 72, ord.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(qo6.M0(2131746865, null), new ki(context, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        return dfVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = qo6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = qo6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = qo6.M0(2131689472, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.a0("FloodWaitTime", null, 2131750604, G);
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            eVar.showDialog(dfVar, true, null);
        }
    }

    public static void k(Context context, krd krdVar, bl blVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = ord.d5;
        if (krdVar != null) {
            v0 = krdVar.f(i);
            v02 = krdVar.f(ord.b5);
            krdVar.f(ord.sj);
            krdVar.f(ord.wj);
            krdVar.f(ord.y8);
            krdVar.f(ord.A8);
            krdVar.f(ord.c6);
            v03 = krdVar.f(ord.Bi);
            v04 = krdVar.f(ord.xi);
            v05 = krdVar.f(ord.zi);
        } else {
            v0 = ord.v0(null, i, false);
            v02 = ord.v0(null, ord.b5, false);
            ord.v0(null, ord.sj, false);
            ord.v0(null, ord.wj, false);
            ord.v0(null, ord.y8, false);
            ord.v0(null, ord.A8, false);
            ord.v0(null, ord.c6, false);
            v03 = ord.v0(null, ord.Bi, false);
            v04 = ord.v0(null, ord.xi, false);
            v05 = ord.v0(null, ord.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        int i4 = v02;
        int i5 = v03;
        mgf mgfVar = new mgf(context, krdVar);
        Object obj = mgfVar.b;
        ((d01) obj).x0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        kk kkVar = new kk(context, krdVar, iArr);
        kkVar.setMinValue(0);
        kkVar.setMaxValue(16);
        kkVar.setTextColor(v0);
        kkVar.setValue(0);
        kkVar.setFormatter(new ji(iArr, (byte) 0));
        lk lkVar = new lk(context, kkVar, (byte) 0);
        lkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        lkVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131753831, null));
        textView.setTextColor(v0);
        sw2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        lkVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        mk mkVar = new mk(context, true, true, false, (byte) 0);
        linearLayout.addView(kkVar, tzg.l(1.0f, 0, 270));
        mkVar.setPadding(0, 0, 0, 0);
        mkVar.setGravity(17);
        mkVar.setTextColor(i5);
        mkVar.setTextSize(an.M(14.0f));
        mkVar.setTypeface(an.o());
        int M = an.M(8.0f);
        mkVar.setBackgroundDrawable(ord.h0(M, M, M, M, i2, i3, i3));
        lkVar.addView(mkVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
        mkVar.setText(qo6.M0(2131751357, null));
        kkVar.setOnValueChangedListener(new l0(mkVar, (byte) 17));
        mkVar.setOnClickListener(new wh(iArr, kkVar, blVar, mgfVar, (byte) 1));
        d01 d01Var = (d01) obj;
        d01Var.Q = lkVar;
        d01Var.show();
        d01Var.p0(i4);
        d01Var.E(i4);
    }

    public static void k0(Context context, krd krdVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject f2 = kq7.w1(i).f2(j);
        LinearLayout j2 = de9.j(context, 1);
        j2.addView(new gdb(context, starGift, f2), tzg.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        qsd.X(textView, ord.d5, krdVar);
        textView.setTextSize(1, 16.0f);
        de9.q(null, null, 2131749265, new Object[]{dm3.G(null, null, f2)}, textView);
        j2.addView(textView, tzg.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(qo6.M0(2131749266, null), new pf(runnable, (byte) 1));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public static mgf l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, qhe qheVar, Runnable runnable, boolean z, boolean z2, krd krdVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        mgf mgfVar = new mgf(context, krdVar);
        Object obj = mgfVar.b;
        ((d01) obj).x0 = false;
        c68 c68Var = new c68(context, krdVar);
        c68Var.setTextOffset(an.M(10.0f));
        c68Var.setItemCount(5);
        c68 c68Var2 = new c68(context, krdVar);
        c68Var2.setItemCount(5);
        c68Var2.setTextOffset(-an.M(10.0f));
        c68 c68Var3 = new c68(context, krdVar);
        c68Var3.setItemCount(5);
        c68Var3.setTextOffset(-an.M(24.0f));
        ck ckVar = new ck(context, c68Var, c68Var2, c68Var3);
        ckVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ckVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        kl4.w(textView, ord.d5, krdVar, 1, 20.0f);
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ckVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        tf tfVar = new tf(c68Var3, i7, c68Var, c68Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(c68Var, tzg.l(0.25f, 0, 270));
        c68Var.setMinValue(1);
        c68Var.setMaxValue(31);
        c68Var.setWrapSelectorWheel(false);
        c68Var.setFormatter(new le3((byte) 17));
        l0 l0Var = new l0(tfVar, (byte) 11);
        c68Var.setOnScrollListener(l0Var);
        c68Var2.setMinValue(0);
        c68Var2.setMaxValue(11);
        c68Var2.setWrapSelectorWheel(false);
        linearLayout.addView(c68Var2, tzg.l(0.5f, 0, 270));
        c68Var2.setFormatter(new le3((byte) 18));
        c68Var2.setOnScrollListener(l0Var);
        c68Var3.setMinValue(i3);
        c68Var3.setMaxValue(i7);
        c68Var3.setWrapSelectorWheel(false);
        c68Var3.setFormatter(new uf(i7, (byte) 0));
        linearLayout.addView(c68Var3, tzg.l(0.25f, 0, 270));
        c68Var3.setOnScrollListener(l0Var);
        if (tL_birthday != null) {
            c68Var.setValue(tL_birthday.day);
            c68Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                c68Var3.setValue(tL_birthday.year);
            } else {
                c68Var3.setValue(i7);
            }
        } else {
            c68Var.setValue(calendar.get(5));
            c68Var2.setValue(calendar.get(2));
            c68Var3.setValue(i7);
        }
        tfVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            pj6 pj6Var = new pj6(context, null);
            pj6Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
            pj6Var.setTextSize(1, 13.0f);
            qsd.X(pj6Var, ord.k5, krdVar);
            qsd.G(pj6Var, ord.Rc, krdVar);
            pj6Var.setGravity(17);
            frameLayout2.addView(pj6Var, tzg.e(-2, -2, 17));
            ckVar.addView(frameLayout2, tzg.o(-1, -2));
            int i8 = mfe.w0;
            bf bfVar = new bf(i8, pj6Var, (byte) 1);
            bfVar.run();
            e38.f(i8).h(frameLayout2, e38.m0, new yi2(bfVar, (byte) 2));
            b03.r(i8).D(false);
        }
        if (z) {
            z71 z71Var = new z71(krdVar, context, false);
            z71Var.i(qo6.M0(2131751593, null), false, true);
            z71Var.setOnClickListener(new vf(c68Var3, i7, tfVar, (byte) 0));
            ckVar.addView(z71Var, tzg.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        textView2.setGravity(17);
        qsd.X(textView2, ord.Bi, krdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setText(str2);
        int M = an.M(24.0f);
        int i9 = ord.xi;
        int u0 = ord.u0(i9, krdVar);
        int i10 = ord.zi;
        int u02 = ord.u0(i10, krdVar);
        e4a h0 = ord.h0(M, M, M, M, u0, u02, u02);
        msd M2 = qsd.M(i9);
        msd M3 = qsd.M(i10);
        textView2.setBackground(h0);
        qsd.j(textView2, h0, M2, M3, krdVar);
        m6h.b(textView2, 0.02f, 1.2f);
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
        ckVar.addView(textView2, tzg.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new wf(c68Var, c68Var2, c68Var3, i7, mgfVar, qheVar));
        if (z2) {
            z71 z71Var2 = new z71(krdVar, context, false);
            z71Var2.i(qo6.M0(2131753669, null), false, true);
            z71Var2.f();
            z71Var2.setOnClickListener(new s(mgfVar, qheVar, (byte) 12));
            ckVar.addView(z71Var2, tzg.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((d01) obj).Q = ckVar;
        return mgfVar;
    }

    public static void l0(Context context, krd krdVar, String str, boolean z, final jhe jheVar) {
        int i;
        if (!an.G1(context)) {
            return;
        }
        final df[] dfVarArr = new df[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(2131747344, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = ord.d5;
        qsd.X(textView, i2, krdVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(an.M(14.0f), an.M(12.0f), an.M(14.0f), an.M(12.0f));
        ShapeDrawable Z = ord.Z(an.M(22.0f), ord.q1(0.06f, ord.u0(i2, krdVar)));
        msd K = qsd.K(0.06f, i2);
        textView.setBackground(Z);
        qsd.j(textView, Z, K, null, krdVar);
        final al2 al2Var = new al2(1, krdVar, context);
        al2Var.setMultiline(true);
        al2Var.getTextView().getLayoutParams().width = -1;
        al2Var.getTextView().setSingleLine(false);
        al2Var.getTextView().setMaxLines(3);
        al2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752820;
        } else {
            i = 2131752819;
        }
        al2Var.e(qo6.M0(i, null), "", false, false, false);
        al2Var.setOnClickListener(new mf(al2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, tzg.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(al2Var, tzg.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        dfVar.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
        alertDialog$Builder.j(qo6.M0(2131747382, null), new ve() {
            @Override
            public final void o(df dfVar2, int i3) {
                byte b = r4;
                df[] dfVarArr2 = dfVarArr;
                al2 al2Var2 = al2Var;
                jhe jheVar2 = jheVar;
                switch (b) {
                    case 0:
                        jheVar2.a(Boolean.TRUE, Boolean.valueOf(al2Var2.b()));
                        df dfVar3 = dfVarArr2[0];
                        if (dfVar3 != null) {
                            dfVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        jheVar2.a(Boolean.FALSE, Boolean.valueOf(al2Var2.b()));
                        df dfVar4 = dfVarArr2[0];
                        if (dfVar4 != null) {
                            dfVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(qo6.M0(2131752532, null), new ve() {
            @Override
            public final void o(df dfVar2, int i3) {
                byte b = r4;
                df[] dfVarArr2 = dfVarArr;
                al2 al2Var2 = al2Var;
                jhe jheVar2 = jheVar;
                switch (b) {
                    case 0:
                        jheVar2.a(Boolean.TRUE, Boolean.valueOf(al2Var2.b()));
                        df dfVar3 = dfVarArr2[0];
                        if (dfVar3 != null) {
                            dfVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        jheVar2.a(Boolean.FALSE, Boolean.valueOf(al2Var2.b()));
                        df dfVar4 = dfVarArr2[0];
                        if (dfVar4 != null) {
                            dfVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        dfVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, f31 f31Var, TLRPC.WebPage webPage, krd krdVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!an.G1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!g31.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = g31.d(str, z);
            wi2 wi2Var = new wi2(context, str, j, z2, f31Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
            String M0 = qo6.M0(2131747344, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = ord.d5;
            qsd.X(textView, i, krdVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(an.M(14.0f), an.M(12.0f), an.M(14.0f), an.M(12.0f));
            ShapeDrawable Z = ord.Z(an.M(22.0f), ord.q1(0.06f, ord.u0(i, krdVar)));
            msd K = qsd.K(0.06f, i);
            textView.setBackground(Z);
            qsd.j(textView, Z, K, null, krdVar);
            LinearLayout j2 = de9.j(context, 1);
            j2.addView(textView, tzg.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = g5f.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                g5f g5fVar = new g5f(context, krdVar);
                g5fVar.setWebPage(webPage);
                j2.addView(g5fVar, tzg.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            dfVar.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
            alertDialog$Builder.j(qo6.M0(2131747382, null), new l0(wi2Var, (byte) 18));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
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
        g31.t(context, parse, z5, z2, z6, f31Var, null, false, true, false, false);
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
        pj6 pj6Var = new pj6(context, null);
        e38.i(pj6Var);
        qsd.X(pj6Var, ord.d5, null);
        qsd.G(pj6Var, ord.Rc, null);
        pj6Var.setTextSize(1, 16.0f);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        pj6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        df dfVar = alertDialog$Builder.a;
        dfVar.K = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        je0 je0Var = new je0((krd) null);
        je0Var.s(an.M(18.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(20.0f));
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(vg0Var, tzg.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        qsd.W(i5bVar, ord.y8, null);
        i5bVar.setTextSize(20);
        i5bVar.setTypeface(an.o());
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        i5bVar.setGravity(i3 | 16);
        i5bVar.setEllipsizeByGradient(true);
        i5bVar.l(user.first_name, false);
        if (user.scam) {
            i5bVar.i(ord.d1);
        } else if (user.fake) {
            i5bVar.i(ord.e1);
        } else if (user.verified) {
            Drawable e = w50.e(context, 2131232831);
            int i11 = ord.t9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.x(i5bVar, e, i11, null, mode);
            Drawable e2 = w50.e(context, 2131232832);
            qsd.x(i5bVar, e2, ord.u9, null, mode);
            i5bVar.i(new kr2(e, e2));
        }
        TextView textView = new TextView(context);
        qsd.X(textView, ord.g5, null);
        g19.x(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new of(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(qo6.M0(2131747969, null).concat("  "));
        hr2 hr2Var = new hr2(2131230879, 0);
        hr2Var.n = 1;
        hr2Var.c(an.M(10.0f));
        valueOf.setSpan(hr2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = qo6.a0;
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
        frameLayout.addView(i5bVar, tzg.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = qo6.a0;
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
        frameLayout.addView(textView, tzg.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (qo6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(pj6Var, tzg.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (zfe.B(user)) {
            je0Var.p = 0.8f;
            je0Var.f(12);
            r5 = 0;
            vg0Var.m(null, null, je0Var, user);
        } else {
            r5 = 0;
            je0Var.p = 1.0f;
            eVar.getCurrentAccount();
            je0Var.q(user);
            vg0Var.g(user, je0Var);
        }
        alertDialog$Builder.j(qo6.M0(2131744368, r5), new pf(runnable, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131752532, r5), r5);
        eVar.showDialog(dfVar, false, new qf(runnable2, (byte) 0));
        pj6Var.setText(an.S2(qo6.M0(2131752839, r5), -1, 0, new rf(dfVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static mgf o(Activity activity, ts7 ts7Var, krd krdVar) {
        if (activity == null) {
            return null;
        }
        mgf mgfVar = new mgf(activity, krdVar);
        Object obj = mgfVar.b;
        ((d01) obj).x0 = false;
        c68 c68Var = new c68(activity, krdVar);
        c68Var.setTextOffset(an.M(10.0f));
        c68Var.setItemCount(5);
        c68 c68Var2 = new c68(activity, krdVar);
        c68Var2.setItemCount(5);
        c68Var2.setTextOffset(-an.M(10.0f));
        c68 c68Var3 = new c68(activity, krdVar);
        c68Var3.setItemCount(5);
        c68Var3.setTextOffset(-an.M(24.0f));
        uj ujVar = new uj(activity, c68Var, c68Var2, c68Var3, (byte) 6);
        ujVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ujVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(qo6.M0(2131752055, null));
        kl4.w(textView, ord.d5, krdVar, 1, 20.0f);
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        ac acVar = new ac(activity, (byte) 7);
        linearLayout.addView(c68Var, tzg.l(0.25f, 0, 270));
        c68Var.setMinValue(1);
        c68Var.setMaxValue(31);
        c68Var.setWrapSelectorWheel(false);
        c68Var.setFormatter(new vh((byte) 12));
        lh lhVar = new lh(c68Var, c68Var2, c68Var3, (byte) 2);
        c68Var.setOnValueChangedListener(lhVar);
        c68Var2.setMinValue(0);
        c68Var2.setMaxValue(11);
        c68Var2.setWrapSelectorWheel(false);
        linearLayout.addView(c68Var2, tzg.l(0.5f, 0, 270));
        c68Var2.setFormatter(new vh((byte) 13));
        c68Var2.setOnValueChangedListener(lhVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        c68Var3.setMinValue(i);
        c68Var3.setMaxValue(i2);
        c68Var3.setWrapSelectorWheel(false);
        c68Var3.setFormatter(new vh((byte) 14));
        linearLayout.addView(c68Var3, tzg.l(0.25f, 0, 270));
        c68Var3.setOnValueChangedListener(lhVar);
        c68Var.setValue(31);
        c68Var2.setValue(12);
        c68Var3.setValue(i2);
        b(c68Var, c68Var2, c68Var3);
        acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        acVar.setGravity(17);
        qsd.X(acVar, ord.Bi, krdVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(an.o());
        acVar.setText(qo6.M0(2131748707, null));
        int M = an.M(8.0f);
        int i3 = ord.xi;
        int u0 = ord.u0(i3, krdVar);
        int i4 = ord.zi;
        int u02 = ord.u0(i4, krdVar);
        e4a h0 = ord.h0(M, M, M, M, u0, u02, u02);
        msd M2 = qsd.M(i3);
        msd M3 = qsd.M(i4);
        acVar.setBackground(h0);
        qsd.j(acVar, h0, M2, M3, krdVar);
        ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new rh(c68Var, c68Var2, c68Var3, calendar, ts7Var, mgfVar, (byte) 2));
        ((d01) obj).Q = ujVar;
        return mgfVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, f31 f31Var, TLRPC.WebPage webPage, krd krdVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof rx1) {
                j = ((rx1) eVar).E8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, f31Var, webPage, krdVar);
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
        if (eVar.getParentActivity() != null && user != null && !zfe.z(user) && mfe.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = qo6.M0(2131743058, null);
                a0 = qo6.a0("VideoCallAlert", null, 2131743059, zfe.r(user));
            } else {
                M0 = qo6.M0(2131752574, null);
                a0 = qo6.a0("CallAlert", null, 2131752575, zfe.r(user));
            }
            TextView textView = new TextView(parentActivity);
            e38.i(textView);
            qsd.X(textView, ord.d5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (qo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(an.X2(a0));
            je0 je0Var = new je0((krd) null);
            je0Var.s(an.M(12.0f));
            je0Var.p = 1.0f;
            eVar.getCurrentAccount();
            je0Var.q(user);
            vg0 vg0Var = new vg0(parentActivity);
            vg0Var.setRoundRadius(an.M(20.0f));
            vg0Var.g(user, je0Var);
            if (qo6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(vg0Var, tzg.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            kl4.w(textView2, ord.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (qo6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = qo6.a0;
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
            frameLayout.addView(textView2, tzg.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (qo6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, tzg.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(qo6.M0(2131752577, null), new vi(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, krd krdVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = kq7.w1(i).l3;
        if ((i2 & 1) != 0) {
            w50.t(null, 2131748325, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            w50.t(null, 2131748327, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            w50.t(null, 2131748323, arrayList, 3, arrayList2);
        }
        arrayList.add(qo6.M0(2131748326, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        alertDialog$Builder.a.V = qo6.M0(2131748324, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            yj9 yj9Var = new yj9(activity, krdVar);
            yj9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            yj9Var.setTag(Integer.valueOf(i3));
            a(yj9Var, ord.a7, ord.y5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (pxa.j0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            yj9Var.b(charSequence, z2);
            int i4 = ord.c6;
            e4a d0 = ord.d0(ord.v0(null, i4, false), 2, -1);
            msd M = qsd.M(i4);
            yj9Var.setBackground(d0);
            qsd.j(yj9Var, d0, null, M, null);
            linearLayout.addView(yj9Var);
            yj9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        }
        df o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.rs7 r37, defpackage.krd r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, rs7, krd):void");
    }

    public static void q0(int i, krd krdVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, eVar.getParentActivity());
            String M0 = qo6.M0(2131743365, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            if (i == 1) {
                dfVar.X = qo6.M0(2131751010, null);
            } else if (i == 2) {
                dfVar.X = qo6.M0(2131751022, null);
            } else if (i == 3) {
                dfVar.X = qo6.M0(2131751016, null);
            } else if (i == 4) {
                dfVar.X = qo6.M0(2131751009, null);
            } else if (i == 5) {
                dfVar.X = qo6.M0(2131751021, null);
            } else if (i == 6) {
                dfVar.X = qo6.M0(2131751015, null);
            } else if (i == 7) {
                dfVar.X = qo6.M0(2131751013, null);
            } else if (i == 8) {
                dfVar.X = qo6.M0(2131751014, null);
            } else if (i == 9) {
                dfVar.X = qo6.M0(2131751005, null);
            } else if (i == 10) {
                dfVar.X = qo6.M0(2131751017, null);
            } else if (i == 11) {
                dfVar.X = qo6.M0(2131751006, null);
            } else if (i == 12) {
                dfVar.X = qo6.M0(2131751018, null);
            } else if (i == 13) {
                dfVar.X = qo6.M0(2131751003, null);
            } else if (i == 14) {
                dfVar.X = qo6.M0(2131751004, null);
            } else if (i == 15) {
                dfVar.X = qo6.M0(2131751011, null);
            } else if (i == 16) {
                dfVar.X = qo6.M0(2131751012, null);
            } else if (i == 17) {
                dfVar.X = qo6.M0(2131751023, null);
            } else if (i == 18) {
                dfVar.X = qo6.M0(2131751024, null);
            } else if (i == 19) {
                dfVar.X = qo6.M0(2131751019, null);
            } else if (i == 20) {
                dfVar.X = qo6.M0(2131751020, null);
            } else if (i == 21) {
                dfVar.X = qo6.M0(2131751007, null);
            } else if (i == 22) {
                dfVar.X = qo6.M0(2131751008, null);
            }
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            eVar.showDialog(dfVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, rs7 rs7Var) {
        krd krdVar;
        if (eVar != null) {
            krdVar = eVar.getResourceProvider();
        } else {
            krdVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, rs7Var, krdVar);
    }

    public static df r0(e eVar, String str, String str2, krd krdVar) {
        if (eVar == null) {
            eVar = LaunchActivity.T();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            df dfVar = L(eVar.getParentActivity(), str, str2, null, null, krdVar).a;
            eVar.showDialog(dfVar);
            return dfVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.rs7 r53, final defpackage.krd r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, rs7, krd):void");
    }

    public static df s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        df M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.d(-1)) != null) {
            qsd.X(textView, ord.k7, null);
        }
        return M;
    }

    public static df t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, krd krdVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = kq7.w1(mfe.w0).c4;
        final String p = c58.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = qz6.g("color_", p, sharedPreferences, -16776961);
            } else if (dm3.y(j)) {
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
        LinearLayout m = kl4.m(activity, 1);
        String[] strArr = {qo6.M0(2131751935, null), qo6.M0(2131751940, null), qo6.M0(2131751929, null), qo6.M0(2131751941, null), qo6.M0(2131751942, null), qo6.M0(2131751943, null), qo6.M0(2131751931, null), qo6.M0(2131751936, null), qo6.M0(2131751930, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            yj9 yj9Var = new yj9(activity, krdVar);
            yj9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            yj9Var.setTag(Integer.valueOf(i4));
            int i5 = nod.e[i4];
            yj9Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == nod.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            yj9Var.b(str, z);
            m.addView(yj9Var);
            yj9Var.setOnClickListener(new hh(m, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        String M0 = qo6.M0(2131748628, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(qo6.M0(2131745106, null), new ve() {
            @Override
            public final void o(df dfVar2, int i6) {
                SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(w50.i("color_", p), iArr2[0]);
                    c58.n(mfe.w0).f(j3, j2);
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
                    c58.n(mfe.w0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(qo6.M0(2131748627, null), new fh(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(qo6.M0(2131751523, null), new n(p, runnable, (byte) 5));
        }
        return dfVar;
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
        String M0 = qo6.M0(2131751711, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.a0("ContactNotRegistered", null, 2131751712, b03.m(0, str, str2));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131748816, null), new ug((byte) 0, str3, eVar));
        eVar.showDialog(dfVar);
    }

    public static df u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = qo6.M0(2131689472, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = str;
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        if (z) {
            alertDialog$Builder.g(qo6.M0(2131743270, null), new ki(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final ts7 ts7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = ord.F5;
        alertDialog$Builder.l(2131624138, 72, ord.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.X = an.X2(qo6.M0(2131751697, null));
        alertDialog$Builder.j(qo6.M0(2131751696, null), new ve() {
            @Override
            public final void o(df dfVar, int i2) {
                byte b = r2;
                ts7 ts7Var2 = ts7Var;
                switch (b) {
                    case 0:
                        ts7Var2.a(1);
                        return;
                    default:
                        ts7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(qo6.M0(2131751695, null), new ve() {
            @Override
            public final void o(df dfVar, int i2) {
                byte b = r2;
                ts7 ts7Var2 = ts7Var;
                switch (b) {
                    case 0:
                        ts7Var2.a(1);
                        return;
                    default:
                        ts7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(c68 c68Var, c68 c68Var2, c68 c68Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, c68Var2.getValue());
        calendar.set(1, c68Var3.getValue());
        c68Var.setMinValue(1);
        c68Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, wg wgVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final c68 c68Var = new c68(context, null);
        final c68 c68Var2 = new c68(context, null);
        final c68 c68Var3 = new c68(context, null);
        linearLayout.addView(c68Var2, tzg.l(0.3f, 0, -2));
        c68Var2.setOnScrollListener(new z58() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                c68 c68Var4 = c68Var3;
                c68 c68Var5 = c68Var;
                c68 c68Var6 = c68Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            dl.d(c68Var6, c68Var5, c68Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            dl.d(c68Var6, c68Var5, c68Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            dl.d(c68Var6, c68Var5, c68Var4);
                            return;
                        }
                        return;
                }
            }
        });
        c68Var.setMinValue(0);
        c68Var.setMaxValue(11);
        linearLayout.addView(c68Var, tzg.l(0.3f, 0, -2));
        c68Var.setFormatter(new le3((byte) 23));
        c68Var.setOnValueChangedListener(new lh(c68Var2, c68Var, c68Var3, (byte) 0));
        c68Var.setOnScrollListener(new z58() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                c68 c68Var4 = c68Var3;
                c68 c68Var5 = c68Var;
                c68 c68Var6 = c68Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            dl.d(c68Var6, c68Var5, c68Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            dl.d(c68Var6, c68Var5, c68Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            dl.d(c68Var6, c68Var5, c68Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        c68Var3.setMinValue(i + i7);
        c68Var3.setMaxValue(i2 + i7);
        c68Var3.setValue(i7 + i3);
        linearLayout.addView(c68Var3, tzg.l(0.4f, 0, -2));
        c68Var3.setOnValueChangedListener(new lh(c68Var2, c68Var, c68Var3, (byte) 1));
        c68Var3.setOnScrollListener(new z58() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                c68 c68Var4 = c68Var3;
                c68 c68Var5 = c68Var;
                c68 c68Var6 = c68Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            dl.d(c68Var6, c68Var5, c68Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            dl.d(c68Var6, c68Var5, c68Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            dl.d(c68Var6, c68Var5, c68Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(c68Var2, c68Var, c68Var3);
        if (z) {
            d(c68Var2, c68Var, c68Var3);
        }
        if (i4 != -1) {
            c68Var2.setValue(i4);
            c68Var.setValue(i5);
            c68Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(qo6.M0(2131745106, null), new mh(z, c68Var2, c68Var, c68Var3, wgVar));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, bl blVar) {
        Object obj;
        int i;
        if (context == null) {
            return;
        }
        int v0 = ord.v0(null, ord.d5, false);
        int v02 = ord.v0(null, ord.b5, false);
        ord.v0(null, ord.sj, false);
        ord.v0(null, ord.wj, false);
        ord.v0(null, ord.y8, false);
        ord.v0(null, ord.A8, false);
        ord.v0(null, ord.c6, false);
        int v03 = ord.v0(null, ord.Bi, false);
        int v04 = ord.v0(null, ord.xi, false);
        int v05 = ord.v0(null, ord.zi, false);
        mgf mgfVar = new mgf(context, (krd) null);
        Object obj2 = mgfVar.b;
        ((d01) obj2).x0 = false;
        c68 c68Var = new c68(context, null);
        c68Var.setTextColor(v0);
        c68Var.setTextOffset(an.M(10.0f));
        c68Var.setItemCount(5);
        c68 c68Var2 = new c68(context, null);
        c68Var2.setItemCount(5);
        c68Var2.setTextColor(v0);
        c68Var2.setTextOffset(-an.M(10.0f));
        c68 c68Var3 = new c68(context, null);
        c68Var3.setItemCount(5);
        c68Var3.setTextColor(v0);
        c68Var3.setTextOffset(-an.M(34.0f));
        uj ujVar = new uj(context, c68Var, c68Var2, c68Var3, (byte) 2);
        ujVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ujVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        ac acVar = new ac(context, (byte) 2);
        linearLayout.addView(c68Var, tzg.l(0.5f, 0, 270));
        c68Var.setMinValue(0);
        c68Var.setMaxValue(365);
        c68Var.setWrapSelectorWheel(false);
        c68Var.setFormatter(new le3((byte) 26));
        dg dgVar = new dg(c68Var, c68Var2, c68Var3, (byte) 1);
        c68Var.setOnValueChangedListener(dgVar);
        c68Var2.setMinValue(0);
        c68Var2.setMaxValue(23);
        linearLayout.addView(c68Var2, tzg.l(0.2f, 0, 270));
        c68Var2.setFormatter(new le3((byte) 27));
        c68Var2.setOnValueChangedListener(dgVar);
        c68Var3.setMinValue(0);
        c68Var3.setMaxValue(59);
        c68Var3.setValue(0);
        c68Var3.setFormatter(new le3((byte) 28));
        linearLayout.addView(c68Var3, tzg.l(0.3f, 0, 270));
        c68Var3.setOnValueChangedListener(dgVar);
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
                c68Var3.setValue(calendar.get(12));
                c68Var2.setValue(calendar.get(11));
                c68Var.setValue(timeInMillis);
            }
        } else {
            obj = obj2;
            i = v04;
        }
        g(null, null, 0L, 0L, 0, c68Var, c68Var2, c68Var3);
        acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(an.o());
        int M = an.M(8.0f);
        acVar.setBackgroundDrawable(ord.h0(M, M, M, M, i, v05, v05));
        acVar.setText(str2);
        ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new rh(c68Var, c68Var2, c68Var3, calendar, blVar, mgfVar, (byte) 0));
        d01 d01Var = (d01) obj;
        d01Var.Q = ujVar;
        d01Var.show();
        d01Var.p0(v02);
        d01Var.E(v02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.vh7 r51, final android.util.SparseArray[] r52, final defpackage.qh7 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.ro1 r58, final defpackage.krd r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, vh7, android.util.SparseArray[], qh7, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, ro1, krd):void");
    }

    public static df z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = qo6.M0(2131748356, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131748357, null);
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131748359, null), new lf(launchActivity, (byte) 2));
        return dfVar;
    }
}
