package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteExpandCollapseButton;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import androidx.mediarouter.app.OverlayListView;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public final class l87 extends ff {
    public static final short J0;
    public boolean A0;
    public int B0;
    public int C0;
    public int D0;
    public Interpolator E0;
    public final Interpolator F0;
    public final Interpolator G0;
    public Button H;
    public final AccessibilityManager H0;
    public Button I;
    public final z04 I0;
    public ImageButton J;
    public MediaRouteExpandCollapseButton K;
    public FrameLayout L;
    public LinearLayout M;
    public FrameLayout N;
    public ImageView O;
    public TextView P;
    public TextView Q;
    public TextView R;
    public final boolean S;
    public final boolean T;
    public LinearLayout U;
    public RelativeLayout V;
    public LinearLayout W;
    public View X;
    public OverlayListView Y;
    public k87 Z;
    public ArrayList a0;
    public HashSet b0;
    public HashSet c0;
    public HashSet d0;
    public SeekBar e0;
    public j87 f0;
    public t97 g0;
    public final v97 h;
    public int h0;
    public int i0;
    public int j0;
    public final int k0;
    public HashMap l0;
    public aj4 m0;
    public final w77 n;
    public final i87 n0;
    public PlaybackStateCompat o0;
    public MediaDescriptionCompat p0;
    public h87 q0;
    public final t97 r;
    public Bitmap r0;
    public final Context s;
    public Uri s0;
    public boolean t0;
    public Bitmap u0;
    public int v0;
    public boolean w;
    public boolean w0;
    public boolean x;
    public boolean x0;
    public int y;
    public boolean y0;
    public boolean z0;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
        J0 = (short) 30000;
    }

    public l87(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l87.<init>(android.content.Context):void");
    }

    public static void o(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public final void f(int i, View view) {
        e87 e87Var = new e87(view.getLayoutParams().height, i, view, (byte) 0);
        e87Var.setDuration(this.B0);
        e87Var.setInterpolator(this.E0);
        view.startAnimation(e87Var);
    }

    public final boolean h() {
        if (this.p0 == null && this.o0 == null) {
            return false;
        }
        return true;
    }

    public final void i(boolean z) {
        OverlayListView overlayListView;
        HashSet hashSet;
        int firstVisiblePosition = this.Y.getFirstVisiblePosition();
        int i = 0;
        while (true) {
            int childCount = this.Y.getChildCount();
            overlayListView = this.Y;
            if (i >= childCount) {
                break;
            }
            View childAt = overlayListView.getChildAt(i);
            t97 t97Var = (t97) this.Z.getItem(firstVisiblePosition + i);
            if (!z || (hashSet = this.b0) == null || !hashSet.contains(t97Var)) {
                ((LinearLayout) childAt.findViewById(2131296736)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
            i++;
        }
        ArrayList arrayList = overlayListView.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cb8 cb8Var = (cb8) obj;
            cb8Var.j = true;
            cb8Var.k = true;
            aj4 aj4Var = cb8Var.l;
            if (aj4Var != null) {
                l87 l87Var = (l87) aj4Var.c;
                l87Var.d0.remove((t97) aj4Var.b);
                l87Var.Z.notifyDataSetChanged();
            }
        }
        if (!z) {
            j(false);
        }
    }

    public final void j(boolean z) {
        this.b0 = null;
        this.c0 = null;
        this.z0 = false;
        if (this.A0) {
            this.A0 = false;
            t(z);
        }
        this.Y.setEnabled(true);
    }

    public final int k(int i, int i2) {
        float b;
        float f = this.y;
        if (i >= i2) {
            b = ((f * i2) / i) + 0.5f;
        } else {
            b = yz6.b(f, 9.0f, 16.0f, 0.5f);
        }
        return (int) b;
    }

    public final int l(boolean z) {
        if (!z && this.W.getVisibility() != 0) {
            return 0;
        }
        int paddingBottom = this.U.getPaddingBottom() + this.U.getPaddingTop();
        if (z) {
            paddingBottom += this.V.getMeasuredHeight();
        }
        if (this.W.getVisibility() == 0) {
            paddingBottom += this.W.getMeasuredHeight();
        }
        if (z && this.W.getVisibility() == 0) {
            return this.X.getMeasuredHeight() + paddingBottom;
        }
        return paddingBottom;
    }

    public final boolean n() {
        t97 t97Var = this.r;
        if (t97Var.e() && DesugarCollections.unmodifiableList(t97Var.v).size() > 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x = true;
        this.h.a(n97.c, this.n, 2);
        p(v97.e());
    }

    @Override
    public final void onCreate(Bundle bundle) {
        Interpolator interpolator;
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(17170445);
        setContentView(2131492930);
        findViewById(16908315).setVisibility(8);
        g87 g87Var = new g87(this, (byte) 0);
        FrameLayout frameLayout = (FrameLayout) findViewById(2131296562);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new g87(this, (byte) 1));
        LinearLayout linearLayout = (LinearLayout) findViewById(2131296561);
        this.M = linearLayout;
        linearLayout.setOnClickListener(new Object());
        Context context = this.s;
        int f = aif.f(context, 2130968731);
        if (or2.g(f, aif.f(context, 16842801)) < 3.0d) {
            f = aif.f(context, 2130968724);
        }
        Button button = (Button) findViewById(16908314);
        this.H = button;
        button.setText(2131689654);
        this.H.setTextColor(f);
        this.H.setOnClickListener(g87Var);
        Button button2 = (Button) findViewById(16908313);
        this.I = button2;
        button2.setText(2131689661);
        this.I.setTextColor(f);
        this.I.setOnClickListener(g87Var);
        this.R = (TextView) findViewById(2131296566);
        ((ImageButton) findViewById(2131296553)).setOnClickListener(g87Var);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(2131296559);
        this.N = (FrameLayout) findViewById(2131296560);
        g87 g87Var2 = new g87(this, (byte) 2);
        ImageView imageView = (ImageView) findViewById(2131296518);
        this.O = imageView;
        imageView.setOnClickListener(g87Var2);
        findViewById(2131296558).setOnClickListener(g87Var2);
        this.U = (LinearLayout) findViewById(2131296565);
        this.X = findViewById(2131296554);
        this.V = (RelativeLayout) findViewById(2131296573);
        this.P = (TextView) findViewById(2131296557);
        this.Q = (TextView) findViewById(2131296556);
        ImageButton imageButton = (ImageButton) findViewById(2131296555);
        this.J = imageButton;
        imageButton.setOnClickListener(g87Var);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(2131296575);
        this.W = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(2131296578);
        this.e0 = seekBar;
        t97 t97Var = this.r;
        seekBar.setTag(t97Var);
        j87 j87Var = new j87(this);
        this.f0 = j87Var;
        this.e0.setOnSeekBarChangeListener(j87Var);
        this.Y = (OverlayListView) findViewById(2131296576);
        this.a0 = new ArrayList();
        k87 k87Var = new k87(this, this.Y.getContext(), this.a0);
        this.Z = k87Var;
        this.Y.setAdapter((ListAdapter) k87Var);
        this.d0 = new HashSet();
        LinearLayout linearLayout3 = this.U;
        OverlayListView overlayListView = this.Y;
        boolean n = n();
        int f2 = aif.f(context, 2130968731);
        int f3 = aif.f(context, 2130968732);
        if (n && aif.b(context) == -570425344) {
            f3 = f2;
            f2 = -1;
        }
        linearLayout3.setBackgroundColor(f2);
        overlayListView.setBackgroundColor(f3);
        linearLayout3.setTag(Integer.valueOf(f2));
        overlayListView.setTag(Integer.valueOf(f3));
        MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) this.e0;
        LinearLayout linearLayout4 = this.U;
        int b = aif.b(context);
        if (Color.alpha(b) != 255) {
            b = or2.l(b, ((Integer) linearLayout4.getTag()).intValue());
        }
        mediaRouteVolumeSlider.a(b, b);
        HashMap hashMap = new HashMap();
        this.l0 = hashMap;
        hashMap.put(t97Var, this.e0);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(2131296563);
        this.K = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.r = new g87(this, (byte) 3);
        if (this.y0) {
            interpolator = this.F0;
        } else {
            interpolator = this.G0;
        }
        this.E0 = interpolator;
        this.B0 = context.getResources().getInteger(2131361804);
        this.C0 = context.getResources().getInteger(2131361805);
        this.D0 = context.getResources().getInteger(2131361806);
        this.w = true;
        s();
    }

    @Override
    public final void onDetachedFromWindow() {
        this.h.h(this.n);
        p(null);
        this.x = false;
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        int i2;
        if (i != 25 && i != 24) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.T || !this.y0) {
            if (i == 25) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            this.r.k(i2);
        }
        return true;
    }

    @Override
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 25 && i != 24) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    public final void p(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        MediaDescriptionCompat a;
        PlaybackStateCompat h;
        aj4 aj4Var = this.m0;
        i87 i87Var = this.n0;
        PlaybackStateCompat playbackStateCompat = null;
        if (aj4Var != null) {
            aj4Var.G(i87Var);
            this.m0 = null;
        }
        if (mediaSessionCompat$Token == null || !this.x) {
            return;
        }
        aj4 aj4Var2 = new aj4(this.s, mediaSessionCompat$Token);
        this.m0 = aj4Var2;
        aj4Var2.y(i87Var);
        MediaMetadata metadata = ((a) this.m0.b).a.getMetadata();
        if (metadata != null) {
            ru ruVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            mediaMetadataCompat.b = metadata;
        } else {
            mediaMetadataCompat = null;
        }
        if (mediaMetadataCompat == null) {
            a = null;
        } else {
            a = mediaMetadataCompat.a();
        }
        this.p0 = a;
        a aVar = (a) this.m0.b;
        MediaSessionCompat$Token mediaSessionCompat$Token2 = aVar.e;
        if (mediaSessionCompat$Token2.a() != null) {
            try {
                h = mediaSessionCompat$Token2.a().h();
            } catch (RemoteException e) {
                Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e);
            }
            this.o0 = h;
            r();
            q(false);
        }
        PlaybackState playbackState = aVar.a.getPlaybackState();
        if (playbackState != null) {
            playbackStateCompat = PlaybackStateCompat.a(playbackState);
        }
        h = playbackStateCompat;
        this.o0 = h;
        r();
        q(false);
    }

    public final void q(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l87.q(boolean):void");
    }

    public final void r() {
        Bitmap bitmap;
        Uri uri;
        Uri uri2;
        Bitmap bitmap2;
        MediaDescriptionCompat mediaDescriptionCompat = this.p0;
        if (mediaDescriptionCompat == null) {
            uri = null;
            bitmap = null;
        } else {
            bitmap = mediaDescriptionCompat.e;
            uri = mediaDescriptionCompat.f;
        }
        h87 h87Var = this.q0;
        if (h87Var == null) {
            bitmap2 = this.r0;
            uri2 = this.s0;
        } else {
            Bitmap bitmap3 = h87Var.a;
            uri2 = h87Var.b;
            bitmap2 = bitmap3;
        }
        if (bitmap2 == bitmap) {
            if (bitmap2 == null) {
                if (uri2 != null) {
                    if (uri2.equals(uri)) {
                        return;
                    }
                } else if (uri == null) {
                    return;
                }
            } else {
                return;
            }
        }
        if (!n() || this.T) {
            h87 h87Var2 = this.q0;
            if (h87Var2 != null) {
                h87Var2.cancel(true);
            }
            h87 h87Var3 = new h87(this);
            this.q0 = h87Var3;
            h87Var3.execute(new Void[0]);
        }
    }

    public final void s() {
        Context context = this.s;
        int a = zhf.a(context);
        getWindow().setLayout(a, -2);
        View decorView = getWindow().getDecorView();
        this.y = (a - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = context.getResources();
        this.h0 = resources.getDimensionPixelSize(2131165330);
        this.i0 = resources.getDimensionPixelSize(2131165329);
        this.j0 = resources.getDimensionPixelSize(2131165331);
        this.r0 = null;
        this.s0 = null;
        r();
        q(false);
    }

    public final void t(boolean z) {
        this.N.requestLayout();
        this.N.getViewTreeObserver().addOnGlobalLayoutListener(new d87(this, z));
    }

    public final void u(boolean z) {
        int i;
        View view = this.X;
        int i2 = 0;
        if (this.W.getVisibility() == 0 && z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        LinearLayout linearLayout = this.U;
        if (this.W.getVisibility() == 8 && !z) {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
    }
}
