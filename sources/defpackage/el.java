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
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class el {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ef A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder W2 = cn.W2(uo6.M0(2131746869, null));
        ef efVar = alertDialog$Builder.a;
        efVar.X = W2;
        int i = d7c.F5;
        alertDialog$Builder.l(2131624140, 72, d7c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(uo6.M0(2131746865, null), new kg(activity, (byte) 0));
        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
        return efVar;
    }

    public static ef B(Activity activity, boolean z, TLRPC.User user, js7 js7Var, z6c z6cVar) {
        int i;
        int i2;
        int v0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {uo6.M0(2131745173, null), uo6.M0(2131745172, null), uo6.M0(2131745171, null), uo6.M0(2131745170, null)};
        LinearLayout m = pl4.m(activity, 1);
        m.setPadding(0, 0, 0, cn.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(uo6.M0(2131748483, null));
        } else if (user != null) {
            textView.setText(uo6.a0(null, null, 2131748480, lvc.k(user, true)));
        } else {
            textView.setText(uo6.M0(2131748481, null));
        }
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (uo6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        m.addView(textView, eff.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            dj9 dj9Var = new dj9(activity, z6cVar);
            dj9Var.d = (byte) 42;
            dj9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dj9Var.setTag(Integer.valueOf(i5));
            a(dj9Var, d7c.a7, d7c.y5, z6cVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            dj9Var.b(str, z2);
            m.addView(dj9Var);
            dj9Var.setOnClickListener(new ih(iArr, m));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        ef efVar = alertDialog$Builder.a;
        if (z) {
            efVar.V = uo6.M0(2131748482, null);
        } else {
            int i6 = d7c.F5;
            if (z6cVar != null) {
                v0 = z6cVar.f(i6);
            } else {
                v0 = d7c.v0(null, i6, false);
            }
            efVar.f0 = new nwa(activity, 0);
            efVar.g0 = v0;
            efVar.h0 = -1;
            if (z6cVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(uo6.M0(2131745015, null), new n(iArr, js7Var, (byte) 7));
        alertDialog$Builder.h(uo6.M0(2131752532, null), null);
        return efVar;
    }

    public static h01 C(final long j, final long j2, final z6c z6cVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        h01 j3 = k09.j(eVar.getParentActivity(), false, 1, z6cVar);
        j3.R = uo6.M0(2131747489, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {uo6.a0("MuteFor", null, 2131747946, uo6.G(1, "Hours", new Object[0])), uo6.a0("MuteFor", null, 2131747946, uo6.G(8, "Hours", new Object[0])), uo6.a0("MuteFor", null, 2131747946, uo6.G(2, "Days", new Object[0])), uo6.M0(2131747947, null)};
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
                t48.n(yuc.w0).T(j, i2, j2);
                e eVar2 = eVar;
                if (b61.a(eVar2)) {
                    b61.z(eVar2, i2, 0, z6cVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, z6c z6cVar, cl clVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = d7c.d5;
        if (z6cVar != null) {
            v0 = z6cVar.f(i);
            v02 = z6cVar.f(d7c.b5);
            z6cVar.f(d7c.sj);
            z6cVar.f(d7c.wj);
            z6cVar.f(d7c.y8);
            z6cVar.f(d7c.A8);
            z6cVar.f(d7c.c6);
            v03 = z6cVar.f(d7c.Bi);
            v04 = z6cVar.f(d7c.xi);
            v05 = z6cVar.f(d7c.zi);
        } else {
            v0 = d7c.v0(null, i, false);
            v02 = d7c.v0(null, d7c.b5, false);
            d7c.v0(null, d7c.sj, false);
            d7c.v0(null, d7c.wj, false);
            d7c.v0(null, d7c.y8, false);
            d7c.v0(null, d7c.A8, false);
            d7c.v0(null, d7c.c6, false);
            v03 = d7c.v0(null, d7c.Bi, false);
            v04 = d7c.v0(null, d7c.xi, false);
            v05 = d7c.v0(null, d7c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        wvd wvdVar = new wvd(context, z6cVar);
        Object obj = wvdVar.b;
        ((h01) obj).x0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        rk rkVar = new rk(context, z6cVar, iArr);
        rkVar.setMinValue(0);
        rkVar.setMaxValue(20);
        rkVar.setTextColor(v0);
        rkVar.setValue(0);
        rkVar.setFormatter(new ki(iArr, (byte) 1));
        mk mkVar = new mk(context, rkVar, (byte) 1);
        mkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        mkVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131747944, null));
        textView.setTextColor(v0);
        yw2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        mkVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(rkVar, eff.l(1.0f, 0, 270));
        rkVar.setOnValueChangedListener(new wh((byte) 19));
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        int M = cn.M(8.0f);
        acVar.setBackgroundDrawable(d7c.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(uo6.M0(2131753820, null));
        mkVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new xh(iArr, rkVar, clVar, wvdVar, (byte) 2));
        h01 h01Var = (h01) obj;
        h01Var.Q = mkVar;
        h01Var.show();
        h01Var.o0(v02);
        h01Var.F(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        HashMap hashMap = new HashMap();
        int i = d7c.F5;
        hashMap.put("info1", Integer.valueOf(d7c.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(d7c.v0(null, i, false)));
        alertDialog$Builder.l(2131624128, 52, d7c.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        efVar.a0 = true;
        alertDialog$Builder.j(uo6.M0(2131751964, null), null);
        efVar.X = str2;
        return alertDialog$Builder;
    }

    public static ef F(Activity activity, long j, final long j2, int i, final Runnable runnable, z6c z6cVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = cq7.w1(yuc.w0).c4;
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
            charSequenceArr = new String[]{uo6.M0(2131747445, null), uo6.M0(2131747447, null), uo6.M0(2131747446, null), uo6.M0(2131747448, null), uo6.M0(2131747444, null)};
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
                charSequenceArr2[0] = uo6.M0(2131747447, null);
                charSequenceArr2[1] = uo6.M0(2131747446, null);
                charSequenceArr2[c] = uo6.M0(2131747448, null);
                charSequenceArr2[3] = uo6.M0(2131747444, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = uo6.M0(2131747447, null);
            charSequenceArr22[1] = uo6.M0(2131747446, null);
            charSequenceArr22[c] = uo6.M0(2131747448, null);
            charSequenceArr22[3] = uo6.M0(2131747444, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = pl4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, z6cVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            dj9 dj9Var = new dj9(activity, z6cVar);
            dj9Var.setPadding(cn.M(4.0f), i7, cn.M(4.0f), i7);
            dj9Var.setTag(Integer.valueOf(i8));
            a(dj9Var, d7c.a7, d7c.y5, z6cVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            dj9Var.b(charSequence, z);
            m.addView(dj9Var);
            dj9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = cq7.w1(yuc.w0).c4.edit();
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
                        t48.n(yuc.w0).f(j4, j2);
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
                        t48.n(yuc.w0).g(i13);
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
        String M0 = uo6.M0(2131747471, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(uo6.M0(2131752532, null), null);
        return efVar;
    }

    public static void G(int i, long j, ab3 ab3Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ii iiVar = new ii(i, j, ab3Var, context, photo);
            h01 h01Var = new h01(1, (z6c) ab3Var, context, true);
            h01Var.E();
            h01Var.R = uo6.M0(2131745774, null);
            h01Var.S = true;
            ji jiVar = new ji(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, ab3Var, iiVar, (byte) 0);
            h01Var.O = new CharSequence[]{uo6.M0(2131745783, null), uo6.M0(2131745789, null), uo6.M0(2131745782, null), uo6.M0(2131745791, null), uo6.M0(2131745788, null), uo6.M0(2131745786, null), uo6.M0(2131745785, null), uo6.M0(2131745787, null)};
            h01Var.P = new int[]{2131232110, 2131232350, 2131232353, 2131232083, 2131232349, 2131232352, 2131232354, 2131232351};
            h01Var.N = jiVar;
            h01Var.show();
        }
    }

    public static wvd H(final Context context, final long j, long j2, int i, boolean z, final cl clVar, Runnable runnable, bl blVar, z6c z6cVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        vj vjVar;
        ViewGroup viewGroup2;
        boolean[] zArr;
        t7 t7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        xl7 xl7Var;
        int[] iArr2;
        final yj yjVar;
        t7 t7Var2;
        int i2;
        View view;
        int i3;
        String[] strArr2;
        vi9 vi9Var;
        xl7 xl7Var2;
        ?? r4;
        int i4;
        final h01 h01Var;
        TLRPC.User b2;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = yuc.h(yuc.w0).e();
        final wvd wvdVar = new wvd(context, z6cVar);
        Object obj2 = wvdVar.b;
        ((h01) obj2).x0 = false;
        final t58 t58Var = new t58(context, z6cVar);
        int i5 = blVar.a;
        int i6 = blVar.c;
        int i7 = blVar.b;
        t58Var.setTextColor(i5);
        t58Var.setTextOffset(cn.M(10.0f));
        t58Var.setItemCount(5);
        final ?? t58Var2 = new t58(context, z6cVar);
        t58Var2.setWrapSelectorWheel(true);
        t58Var2.setAllItemsCount(24);
        t58Var2.setItemCount(5);
        t58Var2.setTextColor(i5);
        t58Var2.setTextOffset(-cn.M(10.0f));
        final ?? t58Var3 = new t58(context, z6cVar);
        t58Var3.setWrapSelectorWheel(true);
        t58Var3.setAllItemsCount(60);
        t58Var3.setItemCount(5);
        t58Var3.setTextColor(i5);
        t58Var3.setTextOffset(-cn.M(34.0f));
        ViewGroup frameLayout2 = new FrameLayout(context);
        vj vjVar2 = new vj(context, t58Var, t58Var2, t58Var3, (byte) 1);
        vjVar2.setClipToPadding(false);
        vjVar2.setClipChildren(false);
        vjVar2.setOrientation(1);
        frameLayout2.addView(vjVar2, eff.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        vjVar2.addView(frameLayout4, eff.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(uo6.M0(2131745070, null));
        } else {
            r22 = 0;
            textView.setText(uo6.M0(2131745421, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        frameLayout4.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!im3.D(j) || j == e || (b2 = cq7.w1(yuc.w0).b2(Long.valueOf(j))) == null || b2.bot || (userStatus = b2.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            vjVar = vjVar2;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = lvc.k(b2, true);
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
            vjVar = vjVar2;
            c = 2;
            zArr = zArr2;
            j3 = e;
            ViewGroup viewGroup3 = frameLayout4;
            t7Var = new t7(context, null, 0, blVar.a, false, z6cVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231253);
            t7Var.setBackground(d7c.d0(i6, 1, -1));
            viewGroup3.addView(t7Var, eff.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, uo6.a0(null, null, 2131745412, str));
            t7Var.setContentDescription(uo6.M0(2131754834, null));
            viewGroup2 = viewGroup3;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, blVar, (byte) 13));
            t7Var.setDelegate(new eg(clVar, zArr, wvdVar, (byte) 0));
        }
        ?? imageView = new ImageView(context2);
        vi9 vi9Var2 = new vi9(2131624129, cn.M(24.0f), cn.M(24.0f), true, null);
        vi9Var2.F(true);
        vi9Var2.h = true;
        vi9Var2.start();
        vi9Var2.I(40);
        vi9Var2.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(vi9Var2);
        imageView.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(d7c.d0(i6, 1, -1));
        viewGroup2.addView(imageView, eff.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(t58Var, eff.l(0.5f, 0, 270));
        t58Var.setMinValue(0);
        t58Var.setMaxValue(365);
        t58Var.setWrapSelectorWheel(false);
        t58Var.setFormatter(new re3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        r58 r58Var = new r58() {
            @Override
            public final void g(t58 t58Var4, int i8) {
                int i9;
                if (j4 == j) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                el.g(ac.this, null, 0L, 0L, i9, t58Var, t58Var2, t58Var3);
            }
        };
        t58Var.setOnValueChangedListener(r58Var);
        t58Var2.setMinValue(0);
        t58Var2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(t58Var2, eff.l(0.2f, 0, 270));
        t58Var2.setFormatter(new re3((byte) 21));
        t58Var2.setOnValueChangedListener(r58Var);
        t58Var3.setMinValue(0);
        t58Var3.setMaxValue(59);
        t58Var3.setValue(0);
        t58Var3.setFormatter(new re3((byte) 22));
        linearLayout.addView(t58Var3, eff.l(0.3f, 0, 270));
        t58Var3.setOnValueChangedListener(r58Var);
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
                t58Var3.setValue(calendar.get(12));
                t58Var2.setValue(calendar.get(11));
                t58Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, t58Var, t58Var2, t58Var3);
        if (ConnectionsManager.getInstance(yuc.w0).isTestBackend()) {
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
            strArr[0] = uo6.M0(2131748139, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = uo6.M0(2131748141, null);
            strArr[4] = uo6.M0(2131748138, null);
            strArr[5] = uo6.M0(2131748142, null);
            strArr[6] = uo6.M0(2131748140, null);
            strArr[7] = uo6.M0(2131748144, null);
            strArr[8] = uo6.M0(2131748143, null);
            strArr[9] = uo6.M0(2131748137, null);
            xl7Var = null;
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
            xl7Var = null;
            strArr[0] = uo6.M0(2131748139, null);
            strArr[1] = uo6.M0(2131748141, null);
            strArr[c2] = uo6.M0(2131748138, null);
            strArr[3] = uo6.M0(2131748142, null);
            strArr[4] = uo6.M0(2131748140, null);
            strArr[5] = uo6.M0(2131748144, null);
            strArr[6] = uo6.M0(2131748143, null);
            strArr[7] = uo6.M0(2131748137, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            yjVar = t58Var2;
            t7Var2 = t7Var3;
            i2 = i7;
            view = imageView;
            i3 = 0;
            strArr2 = strArr3;
            vi9Var = vi9Var2;
            xl7Var2 = xl7Var;
            r4 = xl7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = d7c.s(i2, d7c.q1(0.075f, i5));
            int[] iArr4 = iArr;
            int q1 = d7c.q1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            int M = cn.M(14.0f);
            int s2 = d7c.s(s, q1);
            textView2.setBackground(d7c.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            yjVar = t58Var2;
            i3 = 0;
            t7Var2 = t7Var3;
            view = imageView;
            vi9Var = vi9Var2;
            xl7Var2 = new xl7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            xl7Var2.run();
            frameLayout5.addView(textView2, eff.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            vjVar.addView(frameLayout5, eff.o(-1, -2));
            xl7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(cn.M(34.0f), i3, cn.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(blVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        int i8 = blVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(v6c.e(i8, fArr));
        vjVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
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
                t58 t58Var4 = t58Var;
                yj yjVar2 = yjVar;
                zj zjVar = t58Var3;
                boolean g = el.g(null, null, 0L, 0L, i10, t58Var4, yjVar2, zjVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, t58Var4.getValue());
                calendar4.set(11, yjVar2.getValue());
                calendar4.set(12, zjVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z3 = zArr3[0];
                clVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z3);
                ((h01) wvdVar.b).z0.run();
            }
        });
        h01 h01Var2 = (h01) obj3;
        h01Var2.Q = viewGroup;
        h01Var2.show();
        h01Var2.setOnDismissListener(new rh(runnable, zArr4));
        h01Var2.o0(i9);
        h01Var2.F(i9);
        if (xl7Var != null) {
            i4 = 1;
            h01Var = h01Var2;
            xl7Var.setOnClickListener(new ti(frameLayout, z6cVar, h01Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, xl7Var2));
        } else {
            i4 = 1;
            h01Var = h01Var2;
        }
        final ss5[] ss5VarArr = new ss5[i4];
        final t7 t7Var4 = t7Var2;
        final vi9 vi9Var3 = vi9Var;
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
                vi9 vi9Var4 = vi9Var3;
                int i15 = vi9Var4.e0;
                if (!z3) {
                    if (i15 >= 40) {
                        vi9Var4.I(0);
                    }
                    vi9Var4.L(40);
                    vi9Var4.start();
                } else {
                    if (i15 < 40) {
                        vi9Var4.I(40);
                    }
                    vi9Var4.L(80);
                    vi9Var4.start();
                }
                ss5[] ss5VarArr2 = ss5VarArr;
                ss5 ss5Var = ss5VarArr2[0];
                if (ss5Var != null) {
                    ss5Var.f(true);
                    ss5VarArr2[0] = null;
                }
                cq7 w1 = cq7.w1(yuc.w0);
                long j6 = j;
                TLRPC.User b22 = w1.b2(Long.valueOf(j6));
                TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-j6));
                ss5 ss5Var2 = new ss5(context, 3);
                ss5VarArr2[0] = ss5Var2;
                ss5Var2.t();
                ss5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                ss5Var2.s(20.0f);
                ss5Var2.u(cn.M(12.0f), cn.M(4.0f), d7c.q1(0.25f, -16777216));
                if (fh2.V(O0)) {
                    if (zArr5[0]) {
                        i14 = 2131745416;
                    } else {
                        i14 = 2131745420;
                    }
                    M0 = uo6.M0(i14, null);
                } else if (O0 == null && b22 != null) {
                    if (j6 == j4) {
                        if (zArr5[0]) {
                            i12 = 2131745413;
                        } else {
                            i12 = 2131745417;
                        }
                        M0 = uo6.M0(i12, null);
                    } else {
                        if (zArr5[0]) {
                            i11 = 2131745415;
                        } else {
                            i11 = 2131745419;
                        }
                        M0 = uo6.a0(null, null, i11, lvc.l(b22));
                    }
                } else {
                    if (zArr5[0]) {
                        i10 = 2131745414;
                    } else {
                        i10 = 2131745418;
                    }
                    M0 = uo6.M0(i10, null);
                }
                ss5Var2.v(M0);
                ss5Var2.d = 5000L;
                if (t7Var4 != null) {
                    i13 = 42;
                } else {
                    i13 = -8;
                }
                ss5Var2.p(1.0f, -(i13 + 20));
                ss5Var2.u0 = new pi(ss5Var2, (byte) 0);
                h01 h01Var3 = h01Var;
                h01Var3.b.setClipToPadding(false);
                h01Var3.b.setClipChildren(false);
                h01Var3.b.addView(ss5Var2, eff.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ss5Var2.y();
            }
        });
        return wvdVar;
    }

    public static wvd I(Context context, long j, cl clVar, z6c z6cVar) {
        return H(context, j, -1L, 0, false, clVar, null, new bl(z6cVar), z6cVar);
    }

    public static void J(Context context, long j, cl clVar) {
        H(context, j, -1L, 0, false, clVar, null, new bl(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, z6c z6cVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        if (str == null) {
            str = uo6.M0(2131689472, null);
        }
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new qf(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ef M(Context context, z6c z6cVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = charSequence;
        alertDialog$Builder.j(str2, new qf(runnable, (byte) 4));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        return efVar;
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
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, z6c z6cVar, os7 os7Var) {
        View view;
        Activity X = cn.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        ef[] efVarArr = new ef[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = d7c.d5;
        f8c.X(editTextBoldCursor, i2, z6cVar);
        f8c.D(editTextBoldCursor, d7c.Gi, z6cVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(cn.M(16.0f), cn.M(11.0f), cn.M(16.0f), cn.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(d7c.k6, z6cVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new wg(editTextBoldCursor, i, os7Var, efVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new bk(i, editTextBoldCursor));
        ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.q1(0.06f, d7c.u0(i2, z6cVar)));
        b8c K = f8c.K(0.06f, i2);
        editTextBoldCursor.setBackground(Z);
        f8c.j(editTextBoldCursor, Z, K, null, z6cVar);
        LinearLayout j = hd9.j(context, 1);
        j.addView((View) editTextBoldCursor, eff.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new xg((Object) editTextBoldCursor, i, os7Var, (byte) 0));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new re3((byte) 20));
        efVarArr[0] = efVar;
        if (eVar != null) {
            cn.Y2(X, eVar.getClassGuid());
        }
        ef efVar2 = efVarArr[0];
        efVar2.n0 = false;
        efVar2.setOnDismissListener(new yg(editTextBoldCursor, eVar, X, (byte) 0));
        efVarArr[0].setOnShowListener(new zg(editTextBoldCursor, (byte) 0));
        efVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, z6c z6cVar, os7 os7Var) {
        O(context, eVar, uo6.M0(2131744252, null), uo6.M0(2131744259, null), uo6.M0(2131744233, null), null, 12, uo6.M0(2131751676, null), z6cVar, os7Var);
    }

    public static wvd Q(Context context, long j, final cl clVar, z6c z6cVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int v0 = d7c.v0(null, d7c.d5, false);
        int v02 = d7c.v0(null, d7c.b5, false);
        d7c.v0(null, d7c.sj, false);
        d7c.v0(null, d7c.wj, false);
        d7c.v0(null, d7c.y8, false);
        d7c.v0(null, d7c.A8, false);
        int i7 = d7c.c6;
        d7c.v0(null, i7, false);
        int v03 = d7c.v0(null, d7c.Bi, false);
        int v04 = d7c.v0(null, d7c.xi, false);
        d7c.v0(null, d7c.zi, false);
        if (context == null) {
            return null;
        }
        final wvd wvdVar = new wvd(context, z6cVar);
        Object obj = wvdVar.b;
        ((h01) obj).x0 = false;
        final t58 t58Var = new t58(context, z6cVar);
        t58Var.setTextColor(v0);
        t58Var.setTextOffset(cn.M(10.0f));
        t58Var.setItemCount(5);
        final ?? t58Var2 = new t58(context, z6cVar);
        t58Var2.setWrapSelectorWheel(true);
        t58Var2.setAllItemsCount(24);
        t58Var2.setItemCount(5);
        t58Var2.setTextColor(v0);
        t58Var2.setTextOffset(-cn.M(10.0f));
        final ?? t58Var3 = new t58(context, z6cVar);
        t58Var3.setWrapSelectorWheel(true);
        t58Var3.setAllItemsCount(60);
        t58Var3.setItemCount(5);
        t58Var3.setTextColor(v0);
        t58Var3.setTextOffset(-cn.M(34.0f));
        vj vjVar = new vj(context, t58Var, t58Var2, t58Var3, (byte) 7);
        vjVar.setOrientation(1);
        LinearLayout j2 = hd9.j(context, 1);
        vjVar.addView(j2, eff.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743823;
        } else {
            i2 = 2131746659;
        }
        textView.setText(uo6.M0(i2, null));
        textView.setTextColor(v0);
        yw2.t(textView, 1, 20.0f);
        j2.addView(textView, eff.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        f8c.X(textView2, d7c.t6, z6cVar);
        yw2.q(14.0f, 1, 2131746658, textView2, null);
        j2.addView(textView2, eff.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        lx2 lx2Var = cq7.w1(yuc.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = lx2Var.g(timeUnit) << 1;
        final long g2 = cq7.w1(yuc.w0).r4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(t58Var, eff.l(0.5f, 0, 270));
        t58Var.setMinValue(0);
        t58Var.setMaxValue(365);
        t58Var.setWrapSelectorWheel(false);
        t58Var.setFormatter(new vf(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        r58 r58Var = new r58() {
            @Override
            public final void g(t58 t58Var4, int i9) {
                el.g(ac.this, null, g, g2, i3, t58Var, t58Var2, t58Var3);
            }
        };
        t58Var.setOnValueChangedListener(r58Var);
        t58Var2.setMinValue(0);
        t58Var2.setMaxValue(23);
        linearLayout.addView((View) t58Var2, eff.l(0.2f, 0, 270));
        t58Var2.setFormatter(new re3((byte) 24));
        t58Var2.setOnValueChangedListener(r58Var);
        t58Var3.setMinValue(0);
        t58Var3.setMaxValue(59);
        t58Var3.setValue(0);
        t58Var3.setFormatter(new re3((byte) 25));
        linearLayout.addView((View) t58Var3, eff.l(0.3f, 0, 270));
        t58Var3.setOnValueChangedListener(r58Var);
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
                t58Var3.setValue(calendar.get(12));
                t58Var2.setValue(calendar.get(11));
                t58Var.setValue(timeInMillis);
            }
        } else {
            i4 = v02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i3, t58Var, t58Var2, t58Var3);
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        acVar.setBackground(v6c.e(v04, 8.0f));
        vjVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i9;
                t58 t58Var4 = t58Var;
                wk wkVar = t58Var2;
                xk xkVar = t58Var3;
                boolean g3 = el.g(null, null, j4, j5, b, t58Var4, wkVar, xkVar);
                long epochMilli = LocalDate.now().plusDays(t58Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, wkVar.getValue());
                calendar2.set(12, xkVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                clVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((h01) wvdVar.b).z0.run();
            }
        });
        slf.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748105;
        } else {
            i6 = 2131746656;
        }
        acVar2.setText(uo6.M0(i6, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = cn.M(8.0f);
        int i10 = d7c.X5;
        int v05 = d7c.v0(null, i10, false);
        int v06 = d7c.v0(null, i5, false);
        k3a h0 = d7c.h0(M, M, M, M, v05, v06, v06);
        b8c M2 = f8c.M(i10);
        b8c M3 = f8c.M(i5);
        acVar2.setBackground(h0);
        f8c.j(acVar2, h0, M2, M3, null);
        vjVar.addView(acVar2, eff.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, clVar, wvdVar, (byte) 3));
        slf.b(acVar2, 0.02f, 1.2f);
        h01 h01Var = (h01) obj;
        h01Var.Q = vjVar;
        h01Var.show();
        h01Var.setOnDismissListener(new h5(zArr));
        h01Var.o0(i4);
        h01Var.F(i4);
        return wvdVar;
    }

    public static ef R(e eVar, z6c z6cVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        tj6 tj6Var = new tj6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(uo6.M0(2131753938, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new qk(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        tj6Var.setText(spannableString);
        tj6Var.setTextSize(1, 16.0f);
        f8c.G(tj6Var, d7c.e5, z6cVar);
        f8c.C(tj6Var, d7c.f5, z6cVar);
        tj6Var.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
        tj6Var.setMovementMethod(new ym((byte) 0));
        f8c.X(tj6Var, d7c.d5, z6cVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, eVar.getParentActivity());
        alertDialog$Builder.n(tj6Var);
        String M0 = uo6.M0(2131753939, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(uo6.M0(2131753937, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        return efVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, z6c z6cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        alertDialog$Builder.a.V = uo6.M0(2131748226, null);
        t58 t58Var = new t58(context, null);
        t58Var.setMinValue(0);
        t58Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            t58Var.setValue(i);
        } else if (i == 30) {
            t58Var.setValue(16);
        } else if (i == 60) {
            t58Var.setValue(17);
        } else if (i == 3600) {
            t58Var.setValue(18);
        } else if (i == 86400) {
            t58Var.setValue(19);
        } else if (i == 604800) {
            t58Var.setValue(20);
        } else if (i == 0) {
            t58Var.setValue(0);
        }
        t58Var.setFormatter(new wh((byte) 9));
        alertDialog$Builder.n(t58Var);
        alertDialog$Builder.g(uo6.M0(2131751277, null), new n(encryptedChat, t58Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, c7c c7cVar, b7c b7cVar) {
        b7c b7cVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        f8c.F(editTextBoldCursor, d7c.o5, d7c.p5, d7c.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = uo6.M0(2131747892, null);
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        char c = '\b';
        alertDialog$Builder.j(uo6.M0(2131751676, null), new wfa((byte) 8));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(cn.W2(uo6.M0(2131751037, null)));
        } else {
            textView.setText(uo6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(cn.M(23.0f), cn.M(12.0f), cn.M(23.0f), cn.M(6.0f));
        int i3 = d7c.d5;
        f8c.X(textView, i3, null);
        linearLayout.addView(textView, eff.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        f8c.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(d7c.A6, null);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, eff.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new hj((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        y50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        y50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        y50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        y50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        y50.s(16711680, hashMap, "Red", 16711807, "Rose");
        y50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        y50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        y50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        y50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        y50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        y50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        y50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        y50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        y50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        y50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        y50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        y50.s(65280, hashMap, "Green", 43115, "Jade");
        y50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        y50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        y50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        y50.s(255, hashMap, "Blue", 18347, "Cobalt");
        y50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        y50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        y50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        y50.s(7788522, hashMap, "Sky", 32896, "Teal");
        y50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        y50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        y50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        y50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        y50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        y50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        y50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        y50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        y50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        y50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        y50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        y50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        y50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        y50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        y50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        y50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        y50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        y50.s(16777215, hashMap, "White", 8421504, "Gray");
        y50.s(0, hashMap, "Black", 15266260, "Chrome");
        y50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        y50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        y50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        y50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        y50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (b7cVar == null) {
            b7cVar2 = d7c.B0().i(false);
        } else {
            b7cVar2 = b7cVar;
        }
        if (b7cVar2 == null || (i2 = b7cVar2.c) == 0) {
            i2 = cn.q(d7c.q0())[0];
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
            str = jz6.p((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        zg zgVar = new zg(editTextBoldCursor, (byte) 2);
        ef efVar = alertDialog$Builder.a;
        efVar.setOnShowListener(zgVar);
        eVar.showDialog(efVar);
        editTextBoldCursor.requestFocus();
        efVar.d(-1).setOnClickListener(new ij(eVar, editTextBoldCursor, b7cVar, c7cVar, efVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, cxc cxcVar) {
        if (activity == null) {
            return;
        }
        int v0 = d7c.v0(null, d7c.d5, false);
        int v02 = d7c.v0(null, d7c.b5, false);
        d7c.v0(null, d7c.sj, false);
        d7c.v0(null, d7c.wj, false);
        d7c.v0(null, d7c.y8, false);
        d7c.v0(null, d7c.A8, false);
        d7c.v0(null, d7c.c6, false);
        d7c.v0(null, d7c.Bi, false);
        d7c.v0(null, d7c.xi, false);
        d7c.v0(null, d7c.zi, false);
        h01 j = k09.j(activity, false, 1, null);
        j.x0 = false;
        ?? t58Var = new t58(activity, null);
        vj vjVar = new vj(activity, t58Var);
        vjVar.setOrientation(0);
        vjVar.setWeightSum(1.0f);
        t58Var.setAllItemsCount(24);
        t58Var.setItemCount(5);
        t58Var.setTextColor(v0);
        t58Var.setGravity(5);
        t58Var.setTextOffset(-cn.M(12.0f));
        ?? t58Var2 = new t58(activity, null);
        t58Var2.setWrapSelectorWheel(true);
        t58Var2.setAllItemsCount(60);
        t58Var2.setItemCount(5);
        t58Var2.setTextColor(v0);
        t58Var2.setGravity(3);
        t58Var2.setTextOffset(cn.M(12.0f));
        final ei eiVar = new ei(i2, i3, (uj) t58Var, (wj) t58Var2, i, vjVar);
        vjVar.addView((View) t58Var, eff.l(0.5f, 0, 270));
        t58Var.setFormatter(new wh((byte) 10));
        t58Var.setOnValueChangedListener(new r58() {
            @Override
            public final void g(t58 t58Var3, int i4) {
                byte b = r2;
                ei eiVar2 = eiVar;
                switch (b) {
                    case 0:
                        eiVar2.a(Boolean.TRUE);
                        return;
                    default:
                        eiVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        vjVar.addView((View) t58Var2, eff.l(0.5f, 0, 270));
        t58Var2.setFormatter(new wh((byte) 11));
        t58Var2.setOnValueChangedListener(new r58() {
            @Override
            public final void g(t58 t58Var3, int i4) {
                byte b = r2;
                ei eiVar2 = eiVar;
                switch (b) {
                    case 0:
                        eiVar2.a(Boolean.TRUE);
                        return;
                    default:
                        eiVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        eiVar.a(Boolean.FALSE);
        xj xjVar = new xj(activity, t58Var, t58Var2);
        xjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        xjVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
        xjVar.addView(vjVar, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        d81 d81Var = new d81(null, activity, true);
        d81Var.setRoundRadius(24);
        d81Var.i(uo6.M0(2131745228, null), false, true);
        d81Var.setOnClickListener(new g5(r1, (byte) 1));
        xjVar.addView(d81Var, eff.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = xjVar;
        j.show();
        j.setOnDismissListener(new yg(cxcVar, t58Var, t58Var2, (byte) 1));
        j.o0(v02);
        j.F(v02);
        h01[] h01VarArr = {j};
    }

    public static ef V(Activity activity, final long j, final long j2, String str, final Runnable runnable, z6c z6cVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = cq7.w1(yuc.w0).c4;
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
            strArr = new String[]{uo6.M0(2131743062, null), uo6.M0(2131744922, null), uo6.M0(2131748362, null), uo6.M0(2131743061, null)};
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
            strArr = new String[]{uo6.M0(2131743061, null), uo6.M0(2131743062, null), uo6.M0(2131744922, null), uo6.M0(2131748362, null), uo6.M0(2131747386, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = pl4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            dj9 dj9Var = new dj9(activity, z6cVar);
            dj9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dj9Var.setTag(Integer.valueOf(i3));
            a(dj9Var, d7c.a7, d7c.y5, z6cVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            dj9Var.b(str3, z);
            m.addView(dj9Var);
            dj9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = cq7.w1(yuc.w0).c4.edit();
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
                        t48.n(yuc.w0).f(j3, j2);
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
                            t48.n(yuc.w0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            t48.n(yuc.w0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = yuc.w0;
                            if (equals) {
                                t48.n(i7).g(4);
                            } else {
                                t48.n(i7).g(1);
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
        String M0 = uo6.M0(2131743063, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(uo6.M0(2131752532, null), null);
        return efVar;
    }

    public static ef W(Context context, z6c z6cVar, String[] strArr, int i, String str, String str2, my2 my2Var) {
        z6c z6cVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    z6cVar2 = z6cVar;
                    z = true;
                    break;
                }
            }
        }
        z6cVar2 = z6cVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, context);
        int i3 = d7c.F5;
        alertDialog$Builder.l(i, 72, d7c.v0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder W2 = cn.W2(str);
        ef efVar = alertDialog$Builder.a;
        efVar.X = W2;
        if (z) {
            i2 = 2131746865;
        } else {
            i2 = 2131752852;
        }
        alertDialog$Builder.j(uo6.M0(i2, null), new vh(z, context, atomicBoolean, my2Var, (byte) 0));
        alertDialog$Builder.g(uo6.M0(2131752847, null), new n(atomicBoolean, my2Var, (byte) 6));
        efVar.setOnDismissListener(new ch(atomicBoolean, my2Var, (byte) 1));
        return efVar;
    }

    public static void X(int i, long j, int i2, cxc cxcVar) {
        Y(i, j, i2, cxcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.cxc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.Y(int, long, int, cxc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, cxc cxcVar) {
        z6c ab3Var;
        z6c z6cVar;
        if (arrayList.isEmpty()) {
            cxcVar.a(new HashMap());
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
            long Q1 = cq7.w1(i).Q1(longValue);
            if (Q1 <= j && longValue > j) {
                Q1 = im3.j(cq7.w1(i).T2(longValue));
            }
            hashMap.put(l, Long.valueOf(Q1));
            j2 += Q1;
            long j3 = j;
            zfb.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (Q1 > j3 ? 1 : (Q1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && cq7.w1(i).d4.getLong(k09.n(longValue, "ask_paid_message_", "_price"), j3) < Q1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = cn.v0();
            e T = LaunchActivity.T();
            if (!PhotoViewer.r0().W0()) {
                if (T != null) {
                    if (!T.hasShownSheet()) {
                        ab3Var = T.getResourceProvider();
                        z6cVar = ab3Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) cn.W2(uo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', uo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, uo6.M0(2131748193, null), spannableStringBuilder, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, z6cVar, cxcVar, v0, arrayList, hashMap), z6cVar, true);
                        return true;
                    }
                } else {
                    z6cVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) cn.W2(uo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', uo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, uo6.M0(2131748193, null), spannableStringBuilder2, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, z6cVar, cxcVar, v0, arrayList, hashMap), z6cVar, true);
                    return true;
                }
            }
            ab3Var = new ab3();
            z6cVar = ab3Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) cn.W2(uo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', uo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, uo6.M0(2131748193, null), spannableStringBuilder22, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, z6cVar, cxcVar, v0, arrayList, hashMap), z6cVar, true);
            return true;
        }
        cxcVar.a(hashMap);
        return false;
    }

    public static void a(dj9 dj9Var, int i, int i2, z6c z6cVar) {
        for (int i3 = 0; i3 < dj9Var.getChildCount(); i3++) {
            View childAt = dj9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                f8c.O((RadioButton) childAt, i, i2, z6cVar);
                return;
            }
        }
        dj9Var.a(d7c.u0(i, z6cVar), d7c.u0(i2, z6cVar));
    }

    public static boolean a0(int i, long j) {
        long Q1 = cq7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = im3.j(cq7.w1(i).T2(j));
        }
        if (Q1 > 0 && Q1 > cq7.w1(i).d4.getLong(k09.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(t58 t58Var, t58 t58Var2, t58 t58Var3) {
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
        t58Var3.setMaxValue(i7);
        t58Var3.setMinValue(i4);
        int value = t58Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        t58Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        t58Var2.setMinValue(i2);
        int value2 = t58Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        t58Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        t58Var.setMinValue(i3);
    }

    public static void b0(dl dlVar, ef efVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            cn.x1(dlVar);
            String obj = dlVar.getText().toString();
            int i = d7c.a;
            c7c c7cVar = new c7c();
            File h = a.h();
            c7cVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            c7cVar.a = obj;
            d7c.e0 = d7c.b1(d7c.I.m0);
            c7cVar.I = yuc.w0;
            d7c.w1(c7cVar, true, true, false);
            v28.e().k(v28.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), c7cVar);
            efVar.dismiss();
            SharedPreferences g1 = cq7.g1();
            if (g1.getBoolean("themehint", false)) {
                return;
            }
            g1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), uo6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public static long c(d81 d81Var, t58 t58Var, t58 t58Var2, t58 t58Var3, t58 t58Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((t58Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (t58Var2.getValue() - 120) % 12);
        t58Var.setMinValue(1);
        t58Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = t58Var.getValue();
        int value3 = t58Var3.getValue();
        int value4 = t58Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (d81Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            d81Var.setText(uo6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static android.app.Dialog c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
    }

    public static void d(t58 t58Var, t58 t58Var2, t58 t58Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        t58Var3.setMinValue(i3);
        int value = t58Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        t58Var2.setMinValue(i);
        int value2 = t58Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        t58Var.setMinValue(i2);
    }

    public static void d0(Context context, z6c z6cVar, String str, TLRPC.WebPage webPage, final cxc cxcVar, w92 w92Var) {
        final View view;
        Activity X = cn.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final ef[] efVarArr = new ef[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131746717, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131746718, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = d7c.d5;
        f8c.X(editTextBoldCursor, i, z6cVar);
        f8c.D(editTextBoldCursor, d7c.Gi, z6cVar);
        editTextBoldCursor.setHint(uo6.M0(2131746716, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(cn.M(16.0f), cn.M(13.0f), cn.M(16.0f), cn.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(d7c.k6, z6cVar);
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
                ik ikVar = ik.this;
                String trim = ikVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = el.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    cn.D3(ikVar);
                    return true;
                }
                cxcVar.a(trim);
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.q1(0.06f, d7c.u0(i, z6cVar)));
        b8c K = f8c.K(0.06f, i);
        editTextBoldCursor.setBackground(Z);
        f8c.j(editTextBoldCursor, Z, K, null, z6cVar);
        LinearLayout j = hd9.j(context, 1);
        j.addView((View) editTextBoldCursor, eff.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = skd.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            skd skdVar = new skd(context, z6cVar);
            skdVar.setWebPage(webPage);
            j.addView(skdVar, eff.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
        alertDialog$Builder.j(uo6.M0(2131751277, null), new n(editTextBoldCursor, cxcVar, (byte) 8));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new wh((byte) 8));
        if (w92Var != null) {
            alertDialog$Builder.h(uo6.M0(2131751521, null), new l0(w92Var, (byte) 16));
        }
        efVarArr[0] = efVar;
        efVar.n0 = false;
        efVar.setOnDismissListener(new n1(editTextBoldCursor, (byte) 2));
        efVarArr[0].setOnShowListener(new di(editTextBoldCursor, (byte) 0));
        efVarArr[0].show();
        TextView textView = (TextView) efVarArr[0].d(-3);
        if (textView != null) {
            f8c.X(textView, d7c.k7, null);
        }
    }

    public static void e(TextView textView, t58 t58Var, gk gkVar, hk hkVar) {
        String str;
        String str2;
        int value = t58Var.getValue();
        int value2 = gkVar.getValue();
        int value3 = hkVar.getValue();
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
            str = uo6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = uo6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = uo6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(uo6.a0(null, null, 2131746738, uo6.a0(null, null, 2131746737, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = uo6.M0(2131689472, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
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
                    efVar.X = uo6.M0(2131748397, null);
                    break;
                case 1:
                    efVar.X = uo6.M0(2131746156, null);
                    break;
                case 2:
                    efVar.X = uo6.M0(2131751671, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        efVar.X = uo6.M0(2131752195, null);
                        break;
                    } else {
                        efVar.X = uo6.M0(2131749031, null);
                        break;
                    }
                case 4:
                    efVar.X = uo6.M0(2131743177, null);
                    break;
                case 5:
                    efVar.X = uo6.M0(2131747695, null);
                    alertDialog$Builder.g(uo6.M0(2131747965, null), new i6(eVar, (byte) 1));
                    break;
                case 6:
                    if (z) {
                        efVar.X = uo6.M0(2131752193, null);
                        break;
                    } else {
                        efVar.X = uo6.M0(2131749029, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLMethod_channels_inviteToChannel) {
                        efVar.X = uo6.M0(2131754357, null);
                        break;
                    } else {
                        efVar.X = uo6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    efVar.X = uo6.M0(2131742188, null);
                    break;
                case '\n':
                    efVar.X = uo6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        efVar.X = uo6.M0(2131752196, null);
                        break;
                    } else {
                        efVar.X = uo6.M0(2131749032, null);
                        break;
                    }
                case 14:
                    if (z) {
                        efVar.X = uo6.M0(2131752194, null);
                        break;
                    } else {
                        efVar.X = uo6.M0(2131749030, null);
                        break;
                    }
                case 15:
                    efVar.V = uo6.M0(2131752207, null);
                    if (tLObject instanceof TLMethod_channels_createChannel) {
                        efVar.X = uo6.M0(2131752209, null);
                        break;
                    } else {
                        efVar.X = uo6.M0(2131752208, null);
                        break;
                    }
                case 16:
                    efVar.V = uo6.M0(2131752207, null);
                    efVar.X = uo6.M0(2131743206, null);
                    break;
                case 17:
                    if (z) {
                        efVar.X = uo6.M0(2131752192, null);
                        break;
                    } else {
                        efVar.X = uo6.M0(2131749028, null);
                        break;
                    }
                case 18:
                    efVar.X = uo6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        efVar.X = uo6.M0(2131748753, null);
                        break;
                    } else if (z) {
                        efVar.X = uo6.M0(2131748754, null);
                        break;
                    } else {
                        efVar.X = uo6.M0(2131748751, null);
                        break;
                    }
                case 20:
                    efVar.V = uo6.M0(2131742751, null);
                    efVar.X = uo6.M0(2131742821, null);
                    break;
                default:
                    efVar.X = uo6.M0(2131751028, null) + "\n" + tL_error.text;
                    break;
            }
            y50.v(null, 2131747396, alertDialog$Builder, null);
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
                    user = cq7.w1(i).b2(Long.valueOf(tL_missingInvitee2.user_id));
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
                cn.h3(new pk7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static ef f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, cxc cxcVar, z6c z6cVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            cxcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        hl2[] hl2VarArr = new hl2[1];
        boolean[] zArr = {false};
        ac acVar = new ac(activity, (byte) 10);
        v28.i(acVar);
        f8c.X(acVar, d7c.d5, z6cVar);
        acVar.setTextSize(1, 16.0f);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        acVar.setGravity(i | 48);
        acVar.setText(charSequence);
        nj njVar = new nj(activity, hl2VarArr, (byte) 1);
        ef efVar = alertDialog$Builder.a;
        efVar.K = (byte) 6;
        alertDialog$Builder.n(njVar);
        TextView textView = new TextView(activity);
        pl4.w(textView, d7c.y8, z6cVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        njVar.addView(textView, eff.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (uo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        njVar.addView(acVar, eff.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            hl2 hl2Var = new hl2(1, z6cVar, activity);
            hl2VarArr[0] = hl2Var;
            int i7 = d7c.c6;
            k3a d0 = d7c.d0(d7c.u0(i7, z6cVar), 7, cn.M(12.0f));
            b8c M2 = f8c.M(i7);
            hl2Var.setBackground(d0);
            f8c.j(hl2Var, d0, null, M2, z6cVar);
            hl2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hl2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (uo6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            hl2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            hl2VarArr[0].e(charSequence2, "", false, false, false);
            hl2 hl2Var2 = hl2VarArr[0];
            if (uo6.a0) {
                i6 = cn.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = cn.M(12.0f);
            if (uo6.a0) {
                M = 0;
            } else {
                M = cn.M(4.0f);
            }
            hl2Var2.setPadding(i6, M3, M, cn.M(12.0f));
            njVar.addView(hl2VarArr[0], eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            hl2VarArr[0].setOnClickListener(new zf(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new ag((byte) 0, cxcVar, zArr));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        if (z) {
            efVar.Y0 = true;
        }
        efVar.show();
        return efVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, t58 t58Var, t58 t58Var2, t58 t58Var3) {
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
        int value = t58Var.getValue();
        int value2 = t58Var2.getValue();
        int value3 = t58Var3.getValue();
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
        t58Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            t58Var.setMaxValue(i3);
        }
        int value4 = t58Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        t58Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            t58Var2.setMaxValue(i10);
        }
        int value5 = t58Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        t58Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            t58Var3.setMaxValue(i9);
        }
        int value6 = t58Var3.getValue();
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
            textView.setText(uo6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = uo6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = uo6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = uo6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = uo6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(uo6.a0("VoipChannelScheduleInfo", null, 2131742908, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(uo6.a0("VoipGroupScheduleInfo", null, 2131742787, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.js7 r37, defpackage.z6c r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, js7, z6c):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat O0;
        if (im3.y(j) && (O0 = cq7.w1(i).O0(Long.valueOf(-j))) != null && O0.slowmode_enabled && !fh2.N(O0)) {
            if (!z) {
                TLRPC.ChatFull P0 = cq7.w1(i).P0(O0.id);
                if (P0 == null) {
                    P0 = qs7.a0(i).H0(O0.id, fh2.T(O0), new CountDownLatch(1), false, false, 0);
                }
                if (P0 != null && P0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, O0.title, uo6.M0(2131744829, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(wx1 wx1Var, qh7 qh7Var, long j, z6c z6cVar, vo1 vo1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (wx1Var.getParentActivity() != null && qh7Var != null) {
            k5 accountInstance = wx1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = cq7.w1(accountInstance.a).b2(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = cq7.w1(accountInstance.a).O0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, wx1Var.getParentActivity());
                ef efVar = alertDialog$Builder.a;
                efVar.Q0 = false;
                efVar.R = new n1(vo1Var, (byte) 3);
                efVar.V = uo6.M0(2131753646, null);
                if (user != null) {
                    efVar.X = cn.W2(uo6.a0("BlockUserReplyAlert", null, 2131753640, lvc.k(user, true)));
                } else {
                    efVar.X = cn.W2(uo6.a0("BlockUserReplyAlert", null, 2131753640, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(wx1Var.getParentActivity());
                linearLayout.setOrientation(1);
                hl2[] hl2VarArr = {new hl2(1, z6cVar, wx1Var.getParentActivity())};
                hl2VarArr[0].setBackgroundDrawable(d7c.L0(false));
                hl2VarArr[0].setTag(0);
                hl2VarArr[0].e(uo6.M0(2131751425, null), "", true, false, false);
                hl2 hl2Var = hl2VarArr[0];
                if (uo6.a0) {
                    M = cn.M(16.0f);
                } else {
                    M = cn.M(8.0f);
                }
                if (uo6.a0) {
                    M2 = cn.M(8.0f);
                } else {
                    M2 = cn.M(16.0f);
                }
                hl2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(hl2VarArr[0], eff.o(-1, -2));
                hl2VarArr[0].setOnClickListener(new fg(hl2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(uo6.M0(2131753649, null), new fj(user, accountInstance, wx1Var, chat, qh7Var, hl2VarArr, z6cVar));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                wx1Var.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
                }
            }
        }
    }

    public static ef i(Activity activity, al alVar) {
        if (yuc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        ef efVar = alertDialog$Builder.a;
        ge geVar = efVar.M0;
        ef[] efVarArr = new ef[1];
        LinearLayout m = pl4.m(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (yuc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = yuc.h(i).f();
                le0 le0Var = l5Var.e;
                le0Var.q(f);
                l5Var.a.l(h03.m(0, f.first_name, f.last_name), false);
                yg0 yg0Var = l5Var.c;
                yg0Var.getImageReceiver().d = i;
                yg0Var.g(f, le0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                l5Var.setBackgroundDrawable(d7c.L0(false));
                m.addView(l5Var, eff.o(-1, 50));
                l5Var.setOnClickListener(new b0(efVarArr, geVar, alVar, (byte) 4));
            }
        }
        efVar.V = uo6.M0(2131745227, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(uo6.M0(2131752532, null), null);
        efVarArr[0] = efVar;
        return efVar;
    }

    public static void i0(Context context, int i, long j) {
        h01 h = hd9.h(1, null, context, false);
        LinearLayout j2 = hd9.j(context, 1);
        j2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, eff.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232805);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, eff.e(-1, -1, 17));
        int M = cn.M(80.0f);
        int i2 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.v0(null, i2, false));
        b8c M2 = f8c.M(i2);
        frameLayout2.setBackground(I);
        f8c.j(frameLayout2, I, M2, null, null);
        frameLayout.addView(frameLayout2, eff.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = d7c.A6;
        pl4.w(textView, i3, null, 1, 20.0f);
        textView.setText(uo6.M0(2131752567, null));
        textView.setGravity(17);
        TextView l = hd9.l(j2, textView, eff.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        f8c.X(l, i3, null);
        l.setTextSize(1, 14.0f);
        hd9.q(null, null, 2131752568, new Object[]{im3.k(i, j)}, l);
        l.setGravity(17);
        j2.addView(l, eff.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        d81 d81Var = new d81(null, context, true);
        d81Var.i(uo6.M0(2131752569, null), false, true);
        j2.addView(d81Var, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.Q = j2;
        d81Var.setOnClickListener(new ej(i, d81Var, h, j));
        h.E();
        h.show();
    }

    public static ef j(Context context, z6c z6cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131754196, null);
        ef efVar = alertDialog$Builder.a;
        efVar.X = M0;
        int i = d7c.F5;
        alertDialog$Builder.l(2131624136, 72, d7c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(uo6.M0(2131746865, null), new li(context, (byte) 0));
        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
        return efVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = uo6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = uo6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = uo6.M0(2131689472, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.a0("FloodWaitTime", null, 2131750604, G);
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            eVar.showDialog(efVar, true, null);
        }
    }

    public static void k(Context context, z6c z6cVar, cl clVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = d7c.d5;
        if (z6cVar != null) {
            v0 = z6cVar.f(i);
            v02 = z6cVar.f(d7c.b5);
            z6cVar.f(d7c.sj);
            z6cVar.f(d7c.wj);
            z6cVar.f(d7c.y8);
            z6cVar.f(d7c.A8);
            z6cVar.f(d7c.c6);
            v03 = z6cVar.f(d7c.Bi);
            v04 = z6cVar.f(d7c.xi);
            v05 = z6cVar.f(d7c.zi);
        } else {
            v0 = d7c.v0(null, i, false);
            v02 = d7c.v0(null, d7c.b5, false);
            d7c.v0(null, d7c.sj, false);
            d7c.v0(null, d7c.wj, false);
            d7c.v0(null, d7c.y8, false);
            d7c.v0(null, d7c.A8, false);
            d7c.v0(null, d7c.c6, false);
            v03 = d7c.v0(null, d7c.Bi, false);
            v04 = d7c.v0(null, d7c.xi, false);
            v05 = d7c.v0(null, d7c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        int i4 = v02;
        int i5 = v03;
        wvd wvdVar = new wvd(context, z6cVar);
        Object obj = wvdVar.b;
        ((h01) obj).x0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        lk lkVar = new lk(context, z6cVar, iArr);
        lkVar.setMinValue(0);
        lkVar.setMaxValue(16);
        lkVar.setTextColor(v0);
        lkVar.setValue(0);
        lkVar.setFormatter(new ki(iArr, (byte) 0));
        mk mkVar = new mk(context, lkVar, (byte) 0);
        mkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        mkVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131753831, null));
        textView.setTextColor(v0);
        yw2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        mkVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        nk nkVar = new nk(context, true, true, false, (byte) 0);
        linearLayout.addView(lkVar, eff.l(1.0f, 0, 270));
        nkVar.setPadding(0, 0, 0, 0);
        nkVar.setGravity(17);
        nkVar.setTextColor(i5);
        nkVar.setTextSize(cn.M(14.0f));
        nkVar.setTypeface(cn.o());
        int M = cn.M(8.0f);
        nkVar.setBackgroundDrawable(d7c.h0(M, M, M, M, i2, i3, i3));
        mkVar.addView(nkVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
        nkVar.setText(uo6.M0(2131751357, null));
        lkVar.setOnValueChangedListener(new l0(nkVar, (byte) 17));
        nkVar.setOnClickListener(new xh(iArr, lkVar, clVar, wvdVar, (byte) 1));
        h01 h01Var = (h01) obj;
        h01Var.Q = mkVar;
        h01Var.show();
        h01Var.o0(i4);
        h01Var.F(i4);
    }

    public static void k0(Context context, z6c z6cVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject f2 = cq7.w1(i).f2(j);
        LinearLayout j2 = hd9.j(context, 1);
        j2.addView(new ncb(context, starGift, f2), eff.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setTextSize(1, 16.0f);
        hd9.q(null, null, 2131749265, new Object[]{im3.G(null, null, f2)}, textView);
        j2.addView(textView, eff.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(uo6.M0(2131749266, null), new qf(runnable, (byte) 1));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public static wvd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, cxc cxcVar, Runnable runnable, boolean z, boolean z2, z6c z6cVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        wvd wvdVar = new wvd(context, z6cVar);
        Object obj = wvdVar.b;
        ((h01) obj).x0 = false;
        t58 t58Var = new t58(context, z6cVar);
        t58Var.setTextOffset(cn.M(10.0f));
        t58Var.setItemCount(5);
        t58 t58Var2 = new t58(context, z6cVar);
        t58Var2.setItemCount(5);
        t58Var2.setTextOffset(-cn.M(10.0f));
        t58 t58Var3 = new t58(context, z6cVar);
        t58Var3.setItemCount(5);
        t58Var3.setTextOffset(-cn.M(24.0f));
        dk dkVar = new dk(context, t58Var, t58Var2, t58Var3);
        dkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        dkVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        pl4.w(textView, d7c.d5, z6cVar, 1, 20.0f);
        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        dkVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        uf ufVar = new uf(t58Var3, i7, t58Var, t58Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(t58Var, eff.l(0.25f, 0, 270));
        t58Var.setMinValue(1);
        t58Var.setMaxValue(31);
        t58Var.setWrapSelectorWheel(false);
        t58Var.setFormatter(new re3((byte) 17));
        l0 l0Var = new l0(ufVar, (byte) 11);
        t58Var.setOnScrollListener(l0Var);
        t58Var2.setMinValue(0);
        t58Var2.setMaxValue(11);
        t58Var2.setWrapSelectorWheel(false);
        linearLayout.addView(t58Var2, eff.l(0.5f, 0, 270));
        t58Var2.setFormatter(new re3((byte) 18));
        t58Var2.setOnScrollListener(l0Var);
        t58Var3.setMinValue(i3);
        t58Var3.setMaxValue(i7);
        t58Var3.setWrapSelectorWheel(false);
        t58Var3.setFormatter(new vf(i7, (byte) 0));
        linearLayout.addView(t58Var3, eff.l(0.25f, 0, 270));
        t58Var3.setOnScrollListener(l0Var);
        if (tL_birthday != null) {
            t58Var.setValue(tL_birthday.day);
            t58Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                t58Var3.setValue(tL_birthday.year);
            } else {
                t58Var3.setValue(i7);
            }
        } else {
            t58Var.setValue(calendar.get(5));
            t58Var2.setValue(calendar.get(2));
            t58Var3.setValue(i7);
        }
        ufVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            tj6 tj6Var = new tj6(context, null);
            tj6Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
            tj6Var.setTextSize(1, 13.0f);
            f8c.X(tj6Var, d7c.k5, z6cVar);
            f8c.G(tj6Var, d7c.Rc, z6cVar);
            tj6Var.setGravity(17);
            frameLayout2.addView(tj6Var, eff.e(-2, -2, 17));
            dkVar.addView(frameLayout2, eff.o(-1, -2));
            int i8 = yuc.w0;
            cf cfVar = new cf(i8, tj6Var, (byte) 1);
            cfVar.run();
            v28.f(i8).h(frameLayout2, v28.m0, new fj2(cfVar, (byte) 2));
            h03.r(i8).D(false);
        }
        if (z) {
            d81 d81Var = new d81(z6cVar, context, false);
            d81Var.i(uo6.M0(2131751593, null), false, true);
            d81Var.setOnClickListener(new wf(t58Var3, i7, ufVar, (byte) 0));
            dkVar.addView(d81Var, eff.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        textView2.setGravity(17);
        f8c.X(textView2, d7c.Bi, z6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(str2);
        int M = cn.M(24.0f);
        int i9 = d7c.xi;
        int u0 = d7c.u0(i9, z6cVar);
        int i10 = d7c.zi;
        int u02 = d7c.u0(i10, z6cVar);
        k3a h0 = d7c.h0(M, M, M, M, u0, u02, u02);
        b8c M2 = f8c.M(i9);
        b8c M3 = f8c.M(i10);
        textView2.setBackground(h0);
        f8c.j(textView2, h0, M2, M3, z6cVar);
        slf.b(textView2, 0.02f, 1.2f);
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
        dkVar.addView(textView2, eff.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new xf(t58Var, t58Var2, t58Var3, i7, wvdVar, cxcVar));
        if (z2) {
            d81 d81Var2 = new d81(z6cVar, context, false);
            d81Var2.i(uo6.M0(2131753669, null), false, true);
            d81Var2.f();
            d81Var2.setOnClickListener(new s(wvdVar, cxcVar, (byte) 12));
            dkVar.addView(d81Var2, eff.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((h01) obj).Q = dkVar;
        return wvdVar;
    }

    public static void l0(Context context, z6c z6cVar, String str, boolean z, final vwc vwcVar) {
        int i;
        if (!cn.G1(context)) {
            return;
        }
        final ef[] efVarArr = new ef[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131747344, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = d7c.d5;
        f8c.X(textView, i2, z6cVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
        ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.q1(0.06f, d7c.u0(i2, z6cVar)));
        b8c K = f8c.K(0.06f, i2);
        textView.setBackground(Z);
        f8c.j(textView, Z, K, null, z6cVar);
        final hl2 hl2Var = new hl2(1, z6cVar, context);
        hl2Var.setMultiline(true);
        hl2Var.getTextView().getLayoutParams().width = -1;
        hl2Var.getTextView().setSingleLine(false);
        hl2Var.getTextView().setMaxLines(3);
        hl2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752820;
        } else {
            i = 2131752819;
        }
        hl2Var.e(uo6.M0(i, null), "", false, false, false);
        hl2Var.setOnClickListener(new nf(hl2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, eff.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(hl2Var, eff.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
        alertDialog$Builder.j(uo6.M0(2131747382, null), new we() {
            @Override
            public final void y(ef efVar2, int i3) {
                byte b = r4;
                ef[] efVarArr2 = efVarArr;
                hl2 hl2Var2 = hl2Var;
                vwc vwcVar2 = vwcVar;
                switch (b) {
                    case 0:
                        vwcVar2.a(Boolean.TRUE, Boolean.valueOf(hl2Var2.b()));
                        ef efVar3 = efVarArr2[0];
                        if (efVar3 != null) {
                            efVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        vwcVar2.a(Boolean.FALSE, Boolean.valueOf(hl2Var2.b()));
                        ef efVar4 = efVarArr2[0];
                        if (efVar4 != null) {
                            efVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(uo6.M0(2131752532, null), new we() {
            @Override
            public final void y(ef efVar2, int i3) {
                byte b = r4;
                ef[] efVarArr2 = efVarArr;
                hl2 hl2Var2 = hl2Var;
                vwc vwcVar2 = vwcVar;
                switch (b) {
                    case 0:
                        vwcVar2.a(Boolean.TRUE, Boolean.valueOf(hl2Var2.b()));
                        ef efVar3 = efVarArr2[0];
                        if (efVar3 != null) {
                            efVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        vwcVar2.a(Boolean.FALSE, Boolean.valueOf(hl2Var2.b()));
                        ef efVar4 = efVarArr2[0];
                        if (efVar4 != null) {
                            efVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        efVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, j31 j31Var, TLRPC.WebPage webPage, z6c z6cVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!cn.G1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!k31.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = k31.d(str, z);
            dj2 dj2Var = new dj2(context, str, j, z2, j31Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
            String M0 = uo6.M0(2131747344, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = d7c.d5;
            f8c.X(textView, i, z6cVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
            ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.q1(0.06f, d7c.u0(i, z6cVar)));
            b8c K = f8c.K(0.06f, i);
            textView.setBackground(Z);
            f8c.j(textView, Z, K, null, z6cVar);
            LinearLayout j2 = hd9.j(context, 1);
            j2.addView(textView, eff.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = skd.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                skd skdVar = new skd(context, z6cVar);
                skdVar.setWebPage(webPage);
                j2.addView(skdVar, eff.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
            alertDialog$Builder.j(uo6.M0(2131747382, null), new l0(dj2Var, (byte) 18));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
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
        k31.t(context, parse, z5, z2, z6, j31Var, null, false, true, false, false);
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
        tj6 tj6Var = new tj6(context, null);
        v28.i(tj6Var);
        f8c.X(tj6Var, d7c.d5, null);
        f8c.G(tj6Var, d7c.Rc, null);
        tj6Var.setTextSize(1, 16.0f);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        tj6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        ef efVar = alertDialog$Builder.a;
        efVar.K = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        le0 le0Var = new le0((z6c) null);
        le0Var.s(cn.M(18.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(20.0f));
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(yg0Var, eff.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        f8c.W(q4bVar, d7c.y8, null);
        q4bVar.setTextSize(20);
        q4bVar.setTypeface(cn.o());
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        q4bVar.setGravity(i3 | 16);
        q4bVar.setEllipsizeByGradient(true);
        q4bVar.l(user.first_name, false);
        if (user.scam) {
            q4bVar.i(d7c.d1);
        } else if (user.fake) {
            q4bVar.i(d7c.e1);
        } else if (user.verified) {
            Drawable e = y50.e(context, 2131232831);
            int i11 = d7c.t9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.x(q4bVar, e, i11, null, mode);
            Drawable e2 = y50.e(context, 2131232832);
            f8c.x(q4bVar, e2, d7c.u9, null, mode);
            q4bVar.i(new qr2(e, e2));
        }
        TextView textView = new TextView(context);
        f8c.X(textView, d7c.g5, null);
        k09.x(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (uo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new pf(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(uo6.M0(2131747969, null).concat("  "));
        nr2 nr2Var = new nr2(2131230879, 0);
        nr2Var.n = 1;
        nr2Var.c(cn.M(10.0f));
        valueOf.setSpan(nr2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = uo6.a0;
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
        frameLayout.addView(q4bVar, eff.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = uo6.a0;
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
        frameLayout.addView(textView, eff.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (uo6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(tj6Var, eff.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (lvc.B(user)) {
            le0Var.p = 0.8f;
            le0Var.f(12);
            r5 = 0;
            yg0Var.m(null, null, le0Var, user);
        } else {
            r5 = 0;
            le0Var.p = 1.0f;
            eVar.getCurrentAccount();
            le0Var.q(user);
            yg0Var.g(user, le0Var);
        }
        alertDialog$Builder.j(uo6.M0(2131744368, r5), new qf(runnable, (byte) 0));
        alertDialog$Builder.g(uo6.M0(2131752532, r5), r5);
        eVar.showDialog(efVar, false, new rf(runnable2, (byte) 0));
        tj6Var.setText(cn.R2(uo6.M0(2131752839, r5), -1, 0, new sf(efVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static wvd o(Activity activity, js7 js7Var, z6c z6cVar) {
        if (activity == null) {
            return null;
        }
        wvd wvdVar = new wvd(activity, z6cVar);
        Object obj = wvdVar.b;
        ((h01) obj).x0 = false;
        t58 t58Var = new t58(activity, z6cVar);
        t58Var.setTextOffset(cn.M(10.0f));
        t58Var.setItemCount(5);
        t58 t58Var2 = new t58(activity, z6cVar);
        t58Var2.setItemCount(5);
        t58Var2.setTextOffset(-cn.M(10.0f));
        t58 t58Var3 = new t58(activity, z6cVar);
        t58Var3.setItemCount(5);
        t58Var3.setTextOffset(-cn.M(24.0f));
        vj vjVar = new vj(activity, t58Var, t58Var2, t58Var3, (byte) 6);
        vjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        vjVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(uo6.M0(2131752055, null));
        pl4.w(textView, d7c.d5, z6cVar, 1, 20.0f);
        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        ac acVar = new ac(activity, (byte) 7);
        linearLayout.addView(t58Var, eff.l(0.25f, 0, 270));
        t58Var.setMinValue(1);
        t58Var.setMaxValue(31);
        t58Var.setWrapSelectorWheel(false);
        t58Var.setFormatter(new wh((byte) 12));
        mh mhVar = new mh(t58Var, t58Var2, t58Var3, (byte) 2);
        t58Var.setOnValueChangedListener(mhVar);
        t58Var2.setMinValue(0);
        t58Var2.setMaxValue(11);
        t58Var2.setWrapSelectorWheel(false);
        linearLayout.addView(t58Var2, eff.l(0.5f, 0, 270));
        t58Var2.setFormatter(new wh((byte) 13));
        t58Var2.setOnValueChangedListener(mhVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        t58Var3.setMinValue(i);
        t58Var3.setMaxValue(i2);
        t58Var3.setWrapSelectorWheel(false);
        t58Var3.setFormatter(new wh((byte) 14));
        linearLayout.addView(t58Var3, eff.l(0.25f, 0, 270));
        t58Var3.setOnValueChangedListener(mhVar);
        t58Var.setValue(31);
        t58Var2.setValue(12);
        t58Var3.setValue(i2);
        b(t58Var, t58Var2, t58Var3);
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        f8c.X(acVar, d7c.Bi, z6cVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        acVar.setText(uo6.M0(2131748707, null));
        int M = cn.M(8.0f);
        int i3 = d7c.xi;
        int u0 = d7c.u0(i3, z6cVar);
        int i4 = d7c.zi;
        int u02 = d7c.u0(i4, z6cVar);
        k3a h0 = d7c.h0(M, M, M, M, u0, u02, u02);
        b8c M2 = f8c.M(i3);
        b8c M3 = f8c.M(i4);
        acVar.setBackground(h0);
        f8c.j(acVar, h0, M2, M3, z6cVar);
        vjVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new sh(t58Var, t58Var2, t58Var3, calendar, js7Var, wvdVar, (byte) 2));
        ((h01) obj).Q = vjVar;
        return wvdVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, j31 j31Var, TLRPC.WebPage webPage, z6c z6cVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof wx1) {
                j = ((wx1) eVar).D8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, j31Var, webPage, z6cVar);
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
        if (eVar.getParentActivity() != null && user != null && !lvc.z(user) && yuc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = uo6.M0(2131743058, null);
                a0 = uo6.a0("VideoCallAlert", null, 2131743059, lvc.r(user));
            } else {
                M0 = uo6.M0(2131752574, null);
                a0 = uo6.a0("CallAlert", null, 2131752575, lvc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            v28.i(textView);
            f8c.X(textView, d7c.d5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (uo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(cn.W2(a0));
            le0 le0Var = new le0((z6c) null);
            le0Var.s(cn.M(12.0f));
            le0Var.p = 1.0f;
            eVar.getCurrentAccount();
            le0Var.q(user);
            yg0 yg0Var = new yg0(parentActivity);
            yg0Var.setRoundRadius(cn.M(20.0f));
            yg0Var.g(user, le0Var);
            if (uo6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(yg0Var, eff.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            pl4.w(textView2, d7c.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (uo6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = uo6.a0;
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
            frameLayout.addView(textView2, eff.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (uo6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, eff.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(uo6.M0(2131752577, null), new wi(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, z6c z6cVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = cq7.w1(i).l3;
        if ((i2 & 1) != 0) {
            y50.t(null, 2131748325, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            y50.t(null, 2131748327, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            y50.t(null, 2131748323, arrayList, 3, arrayList2);
        }
        arrayList.add(uo6.M0(2131748326, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        alertDialog$Builder.a.V = uo6.M0(2131748324, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            dj9 dj9Var = new dj9(activity, z6cVar);
            dj9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dj9Var.setTag(Integer.valueOf(i3));
            a(dj9Var, d7c.a7, d7c.y5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (xwa.j0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            dj9Var.b(charSequence, z2);
            int i4 = d7c.c6;
            k3a d0 = d7c.d0(d7c.v0(null, i4, false), 2, -1);
            b8c M = f8c.M(i4);
            dj9Var.setBackground(d0);
            f8c.j(dj9Var, d0, null, M, null);
            linearLayout.addView(dj9Var);
            dj9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        }
        ef o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.hs7 r37, defpackage.z6c r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, hs7, z6c):void");
    }

    public static void q0(int i, z6c z6cVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, eVar.getParentActivity());
            String M0 = uo6.M0(2131743365, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (i == 1) {
                efVar.X = uo6.M0(2131751010, null);
            } else if (i == 2) {
                efVar.X = uo6.M0(2131751022, null);
            } else if (i == 3) {
                efVar.X = uo6.M0(2131751016, null);
            } else if (i == 4) {
                efVar.X = uo6.M0(2131751009, null);
            } else if (i == 5) {
                efVar.X = uo6.M0(2131751021, null);
            } else if (i == 6) {
                efVar.X = uo6.M0(2131751015, null);
            } else if (i == 7) {
                efVar.X = uo6.M0(2131751013, null);
            } else if (i == 8) {
                efVar.X = uo6.M0(2131751014, null);
            } else if (i == 9) {
                efVar.X = uo6.M0(2131751005, null);
            } else if (i == 10) {
                efVar.X = uo6.M0(2131751017, null);
            } else if (i == 11) {
                efVar.X = uo6.M0(2131751006, null);
            } else if (i == 12) {
                efVar.X = uo6.M0(2131751018, null);
            } else if (i == 13) {
                efVar.X = uo6.M0(2131751003, null);
            } else if (i == 14) {
                efVar.X = uo6.M0(2131751004, null);
            } else if (i == 15) {
                efVar.X = uo6.M0(2131751011, null);
            } else if (i == 16) {
                efVar.X = uo6.M0(2131751012, null);
            } else if (i == 17) {
                efVar.X = uo6.M0(2131751023, null);
            } else if (i == 18) {
                efVar.X = uo6.M0(2131751024, null);
            } else if (i == 19) {
                efVar.X = uo6.M0(2131751019, null);
            } else if (i == 20) {
                efVar.X = uo6.M0(2131751020, null);
            } else if (i == 21) {
                efVar.X = uo6.M0(2131751007, null);
            } else if (i == 22) {
                efVar.X = uo6.M0(2131751008, null);
            }
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            eVar.showDialog(efVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, hs7 hs7Var) {
        z6c z6cVar;
        if (eVar != null) {
            z6cVar = eVar.getResourceProvider();
        } else {
            z6cVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, hs7Var, z6cVar);
    }

    public static ef r0(e eVar, String str, String str2, z6c z6cVar) {
        if (eVar == null) {
            eVar = LaunchActivity.T();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            ef efVar = L(eVar.getParentActivity(), str, str2, null, null, z6cVar).a;
            eVar.showDialog(efVar);
            return efVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.hs7 r53, final defpackage.z6c r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, hs7, z6c):void");
    }

    public static ef s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        ef M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.d(-1)) != null) {
            f8c.X(textView, d7c.k7, null);
        }
        return M;
    }

    public static ef t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, z6c z6cVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = cq7.w1(yuc.w0).c4;
        final String p = t48.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = jz6.g("color_", p, sharedPreferences, -16776961);
            } else if (im3.y(j)) {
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
        LinearLayout m = pl4.m(activity, 1);
        String[] strArr = {uo6.M0(2131751935, null), uo6.M0(2131751940, null), uo6.M0(2131751929, null), uo6.M0(2131751941, null), uo6.M0(2131751942, null), uo6.M0(2131751943, null), uo6.M0(2131751931, null), uo6.M0(2131751936, null), uo6.M0(2131751930, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            dj9 dj9Var = new dj9(activity, z6cVar);
            dj9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dj9Var.setTag(Integer.valueOf(i4));
            int i5 = c4c.e[i4];
            dj9Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == c4c.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            dj9Var.b(str, z);
            m.addView(dj9Var);
            dj9Var.setOnClickListener(new ih(m, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        String M0 = uo6.M0(2131748628, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(uo6.M0(2131745106, null), new we() {
            @Override
            public final void y(ef efVar2, int i6) {
                SharedPreferences.Editor edit = cq7.w1(yuc.w0).c4.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(y50.i("color_", p), iArr2[0]);
                    t48.n(yuc.w0).f(j3, j2);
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
                    t48.n(yuc.w0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(uo6.M0(2131748627, null), new gh(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(uo6.M0(2131751523, null), new n(p, runnable, (byte) 5));
        }
        return efVar;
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
        String M0 = uo6.M0(2131751711, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.a0("ContactNotRegistered", null, 2131751712, h03.m(0, str, str2));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131748816, null), new vg((byte) 0, str3, eVar));
        eVar.showDialog(efVar);
    }

    public static ef u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = uo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = str;
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        if (z) {
            alertDialog$Builder.g(uo6.M0(2131743270, null), new li(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final js7 js7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = d7c.F5;
        alertDialog$Builder.l(2131624138, 72, d7c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.X = cn.W2(uo6.M0(2131751697, null));
        alertDialog$Builder.j(uo6.M0(2131751696, null), new we() {
            @Override
            public final void y(ef efVar, int i2) {
                byte b = r2;
                js7 js7Var2 = js7Var;
                switch (b) {
                    case 0:
                        js7Var2.a(1);
                        return;
                    default:
                        js7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(uo6.M0(2131751695, null), new we() {
            @Override
            public final void y(ef efVar, int i2) {
                byte b = r2;
                js7 js7Var2 = js7Var;
                switch (b) {
                    case 0:
                        js7Var2.a(1);
                        return;
                    default:
                        js7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(t58 t58Var, t58 t58Var2, t58 t58Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, t58Var2.getValue());
        calendar.set(1, t58Var3.getValue());
        t58Var.setMinValue(1);
        t58Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, xg xgVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final t58 t58Var = new t58(context, null);
        final t58 t58Var2 = new t58(context, null);
        final t58 t58Var3 = new t58(context, null);
        linearLayout.addView(t58Var2, eff.l(0.3f, 0, -2));
        t58Var2.setOnScrollListener(new q58() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                t58 t58Var4 = t58Var3;
                t58 t58Var5 = t58Var;
                t58 t58Var6 = t58Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            el.d(t58Var6, t58Var5, t58Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            el.d(t58Var6, t58Var5, t58Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            el.d(t58Var6, t58Var5, t58Var4);
                            return;
                        }
                        return;
                }
            }
        });
        t58Var.setMinValue(0);
        t58Var.setMaxValue(11);
        linearLayout.addView(t58Var, eff.l(0.3f, 0, -2));
        t58Var.setFormatter(new re3((byte) 23));
        t58Var.setOnValueChangedListener(new mh(t58Var2, t58Var, t58Var3, (byte) 0));
        t58Var.setOnScrollListener(new q58() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                t58 t58Var4 = t58Var3;
                t58 t58Var5 = t58Var;
                t58 t58Var6 = t58Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            el.d(t58Var6, t58Var5, t58Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            el.d(t58Var6, t58Var5, t58Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            el.d(t58Var6, t58Var5, t58Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        t58Var3.setMinValue(i + i7);
        t58Var3.setMaxValue(i2 + i7);
        t58Var3.setValue(i7 + i3);
        linearLayout.addView(t58Var3, eff.l(0.4f, 0, -2));
        t58Var3.setOnValueChangedListener(new mh(t58Var2, t58Var, t58Var3, (byte) 1));
        t58Var3.setOnScrollListener(new q58() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                t58 t58Var4 = t58Var3;
                t58 t58Var5 = t58Var;
                t58 t58Var6 = t58Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            el.d(t58Var6, t58Var5, t58Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            el.d(t58Var6, t58Var5, t58Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            el.d(t58Var6, t58Var5, t58Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(t58Var2, t58Var, t58Var3);
        if (z) {
            d(t58Var2, t58Var, t58Var3);
        }
        if (i4 != -1) {
            t58Var2.setValue(i4);
            t58Var.setValue(i5);
            t58Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(uo6.M0(2131745106, null), new nh(z, t58Var2, t58Var, t58Var3, xgVar));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, cl clVar) {
        Object obj;
        int i;
        if (context == null) {
            return;
        }
        int v0 = d7c.v0(null, d7c.d5, false);
        int v02 = d7c.v0(null, d7c.b5, false);
        d7c.v0(null, d7c.sj, false);
        d7c.v0(null, d7c.wj, false);
        d7c.v0(null, d7c.y8, false);
        d7c.v0(null, d7c.A8, false);
        d7c.v0(null, d7c.c6, false);
        int v03 = d7c.v0(null, d7c.Bi, false);
        int v04 = d7c.v0(null, d7c.xi, false);
        int v05 = d7c.v0(null, d7c.zi, false);
        wvd wvdVar = new wvd(context, (z6c) null);
        Object obj2 = wvdVar.b;
        ((h01) obj2).x0 = false;
        t58 t58Var = new t58(context, null);
        t58Var.setTextColor(v0);
        t58Var.setTextOffset(cn.M(10.0f));
        t58Var.setItemCount(5);
        t58 t58Var2 = new t58(context, null);
        t58Var2.setItemCount(5);
        t58Var2.setTextColor(v0);
        t58Var2.setTextOffset(-cn.M(10.0f));
        t58 t58Var3 = new t58(context, null);
        t58Var3.setItemCount(5);
        t58Var3.setTextColor(v0);
        t58Var3.setTextOffset(-cn.M(34.0f));
        vj vjVar = new vj(context, t58Var, t58Var2, t58Var3, (byte) 2);
        vjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        vjVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        ac acVar = new ac(context, (byte) 2);
        linearLayout.addView(t58Var, eff.l(0.5f, 0, 270));
        t58Var.setMinValue(0);
        t58Var.setMaxValue(365);
        t58Var.setWrapSelectorWheel(false);
        t58Var.setFormatter(new re3((byte) 26));
        eg egVar = new eg(t58Var, t58Var2, t58Var3, (byte) 1);
        t58Var.setOnValueChangedListener(egVar);
        t58Var2.setMinValue(0);
        t58Var2.setMaxValue(23);
        linearLayout.addView(t58Var2, eff.l(0.2f, 0, 270));
        t58Var2.setFormatter(new re3((byte) 27));
        t58Var2.setOnValueChangedListener(egVar);
        t58Var3.setMinValue(0);
        t58Var3.setMaxValue(59);
        t58Var3.setValue(0);
        t58Var3.setFormatter(new re3((byte) 28));
        linearLayout.addView(t58Var3, eff.l(0.3f, 0, 270));
        t58Var3.setOnValueChangedListener(egVar);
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
                t58Var3.setValue(calendar.get(12));
                t58Var2.setValue(calendar.get(11));
                t58Var.setValue(timeInMillis);
            }
        } else {
            obj = obj2;
            i = v04;
        }
        g(null, null, 0L, 0L, 0, t58Var, t58Var2, t58Var3);
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        int M = cn.M(8.0f);
        acVar.setBackgroundDrawable(d7c.h0(M, M, M, M, i, v05, v05));
        acVar.setText(str2);
        vjVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new sh(t58Var, t58Var2, t58Var3, calendar, clVar, wvdVar, (byte) 0));
        h01 h01Var = (h01) obj;
        h01Var.Q = vjVar;
        h01Var.show();
        h01Var.o0(v02);
        h01Var.F(v02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.qh7 r51, final android.util.SparseArray[] r52, final defpackage.lh7 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.vo1 r58, final defpackage.z6c r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, qh7, android.util.SparseArray[], lh7, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, vo1, z6c):void");
    }

    public static ef z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = uo6.M0(2131748356, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131748357, null);
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131748359, null), new mf(launchActivity, (byte) 2));
        return efVar;
    }
}
