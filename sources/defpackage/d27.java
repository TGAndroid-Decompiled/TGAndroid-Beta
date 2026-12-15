package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class d27 extends dq {
    public static final int k0 = 0;
    public final Context E;
    public boolean F;
    public boolean G;
    public long H;
    public final d1 I;
    public RecyclerView J;
    public b27 K;
    public c27 L;
    public HashMap M;
    public p27 N;
    public HashMap O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public ImageButton S;
    public Button T;
    public ImageView U;
    public View V;
    public ImageView W;
    public TextView X;
    public TextView Y;
    public String Z;
    public yt4 a0;
    public final f17 b0;
    public MediaDescriptionCompat c0;
    public u17 d0;
    public Bitmap e0;
    public final r27 f;
    public Uri f0;
    public boolean g0;
    public final t07 h;
    public Bitmap h0;
    public int i0;
    public final boolean j0;
    public j27 n;
    public p27 r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final ArrayList y;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    public d27(android.content.Context r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d27.<init>(android.content.Context):void");
    }

    public final void e(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            p27 p27Var = (p27) list.get(size);
            if (p27Var.d() || !p27Var.g || !p27Var.h(this.n) || this.r == p27Var) {
                list.remove(size);
            }
        }
    }

    public final void f() {
        Bitmap bitmap;
        Uri uri;
        Uri uri2;
        Bitmap bitmap2;
        MediaDescriptionCompat mediaDescriptionCompat = this.c0;
        if (mediaDescriptionCompat == null) {
            uri = null;
            bitmap = null;
        } else {
            bitmap = mediaDescriptionCompat.e;
            uri = mediaDescriptionCompat.f;
        }
        u17 u17Var = this.d0;
        if (u17Var == null) {
            bitmap2 = this.e0;
            uri2 = this.f0;
        } else {
            Bitmap bitmap3 = u17Var.a;
            uri2 = u17Var.b;
            bitmap2 = bitmap3;
        }
        if (bitmap2 == bitmap && (bitmap2 != null || Objects.equals(uri2, uri))) {
            return;
        }
        u17 u17Var2 = this.d0;
        if (u17Var2 != null) {
            u17Var2.cancel(true);
        }
        u17 u17Var3 = new u17(this);
        this.d0 = u17Var3;
        u17Var3.execute(new Void[0]);
    }

    public final void h(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        yt4 yt4Var = this.a0;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        f17 f17Var = this.b0;
        if (yt4Var != null) {
            yt4Var.l0(f17Var);
            this.a0 = null;
        }
        if (mediaSessionCompat$Token == null || !this.G) {
            return;
        }
        yt4 yt4Var2 = new yt4(this.E, mediaSessionCompat$Token);
        this.a0 = yt4Var2;
        yt4Var2.i0(f17Var);
        MediaMetadata metadata = ((a) this.a0.b).a.getMetadata();
        if (metadata != null) {
            pt ptVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            mediaMetadataCompat.b = metadata;
        } else {
            mediaMetadataCompat = null;
        }
        if (mediaMetadataCompat != null) {
            mediaDescriptionCompat = mediaMetadataCompat.a();
        }
        this.c0 = mediaDescriptionCompat;
        f();
        k();
    }

    public final void i(j27 j27Var) {
        if (j27Var != null) {
            if (!this.n.equals(j27Var)) {
                this.n = j27Var;
                if (this.G) {
                    r27 r27Var = this.f;
                    t07 t07Var = this.h;
                    r27Var.h(t07Var);
                    r27Var.a(j27Var, t07Var, 1);
                    l();
                    return;
                }
                return;
            }
            return;
        }
        ji6.j("selector must not be null");
    }

    public final void j() {
        int a;
        Context context = this.E;
        int i = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = w4f.a(context);
        }
        if (context.getResources().getBoolean(2131034115)) {
            i = -2;
        }
        getWindow().setLayout(a, i);
        this.e0 = null;
        this.f0 = null;
        f();
        k();
        n();
    }

    public final void k() {
        boolean z;
        CharSequence charSequence;
        Bitmap bitmap;
        if (this.N == null && !this.P) {
            z = !this.F;
        } else {
            z = true;
        }
        if (z) {
            this.R = true;
            return;
        }
        this.R = false;
        if (!this.r.g() || this.r.d()) {
            dismiss();
        }
        CharSequence charSequence2 = null;
        if (this.g0 && (((bitmap = this.h0) == null || !bitmap.isRecycled()) && this.h0 != null)) {
            this.W.setVisibility(0);
            this.W.setImageBitmap(this.h0);
            this.W.setBackgroundColor(this.i0);
            this.V.setVisibility(0);
            Bitmap bitmap2 = this.h0;
            RenderScript create = RenderScript.create(this.E);
            Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap2);
            Allocation createTyped = Allocation.createTyped(create, createFromBitmap.getType());
            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            create2.setRadius(10.0f);
            create2.setInput(createFromBitmap);
            create2.forEach(createTyped);
            Bitmap copy = bitmap2.copy(bitmap2.getConfig(), true);
            createTyped.copyTo(copy);
            createFromBitmap.destroy();
            createTyped.destroy();
            create2.destroy();
            create.destroy();
            this.U.setImageBitmap(copy);
        } else {
            Bitmap bitmap3 = this.h0;
            if (bitmap3 != null && bitmap3.isRecycled()) {
                Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.h0);
            }
            this.W.setVisibility(8);
            this.V.setVisibility(8);
            this.U.setImageBitmap(null);
        }
        this.g0 = false;
        this.h0 = null;
        this.i0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.c0;
        if (mediaDescriptionCompat == null) {
            charSequence = null;
        } else {
            charSequence = mediaDescriptionCompat.b;
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.c0;
        if (mediaDescriptionCompat2 != null) {
            charSequence2 = mediaDescriptionCompat2.c;
        }
        boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
        TextView textView = this.X;
        if (!isEmpty) {
            textView.setText(charSequence);
        } else {
            textView.setText(this.Z);
        }
        TextView textView2 = this.Y;
        if (!isEmpty2) {
            textView2.setText(charSequence2);
            this.Y.setVisibility(0);
            return;
        }
        textView2.setVisibility(8);
    }

    public final void l() {
        ArrayList arrayList = this.s;
        arrayList.clear();
        ArrayList arrayList2 = this.w;
        arrayList2.clear();
        ArrayList arrayList3 = this.x;
        arrayList3.clear();
        arrayList.addAll(DesugarCollections.unmodifiableList(this.r.v));
        o27 o27Var = this.r.a;
        r27.b();
        for (p27 p27Var : DesugarCollections.unmodifiableList(o27Var.b)) {
            pd3 b = this.r.b(p27Var);
            if (b != null) {
                f27 f27Var = (f27) b.b;
                if (f27Var != null && f27Var.d) {
                    arrayList2.add(p27Var);
                }
                if (f27Var != null && f27Var.e) {
                    arrayList3.add(p27Var);
                }
            }
        }
        e(arrayList2);
        e(arrayList3);
        v07 v07Var = v07.d;
        Collections.sort(arrayList, v07Var);
        Collections.sort(arrayList2, v07Var);
        Collections.sort(arrayList3, v07Var);
        this.K.G();
    }

    public final void n() {
        boolean z;
        if (this.G) {
            if (SystemClock.uptimeMillis() - this.H >= 300) {
                if (this.N == null && !this.P) {
                    z = !this.F;
                } else {
                    z = true;
                }
                if (z) {
                    this.Q = true;
                    return;
                }
                this.Q = false;
                if (!this.r.g() || this.r.d()) {
                    dismiss();
                }
                this.H = SystemClock.uptimeMillis();
                this.K.F();
                return;
            }
            d1 d1Var = this.I;
            d1Var.removeMessages(1);
            d1Var.sendEmptyMessageAtTime(1, this.H + 300);
        }
    }

    public final void o() {
        if (this.Q) {
            n();
        }
        if (this.R) {
            k();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        this.f.a(this.n, this.h, 1);
        l();
        h(r27.e());
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(2131492922);
        View decorView = getWindow().getDecorView();
        Context context = this.E;
        if (x4f.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        ImageButton imageButton = (ImageButton) findViewById(2131296520);
        this.S = imageButton;
        imageButton.setColorFilter(-1);
        this.S.setOnClickListener(new t17(this, (byte) 0));
        Button button = (Button) findViewById(2131296536);
        this.T = button;
        button.setTextColor(-1);
        this.T.setOnClickListener(new t17(this, (byte) 1));
        this.K = new b27(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296526);
        this.J = recyclerView;
        recyclerView.setAdapter(this.K);
        this.J.setLayoutManager(new qb6());
        this.L = new c27(this);
        this.M = new HashMap();
        this.O = new HashMap();
        this.U = (ImageView) findViewById(2131296528);
        this.V = findViewById(2131296529);
        this.W = (ImageView) findViewById(2131296527);
        TextView textView = (TextView) findViewById(2131296531);
        this.X = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(2131296530);
        this.Y = textView2;
        textView2.setTextColor(-1);
        this.Z = context.getResources().getString(2131689638);
        this.F = true;
        j();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        this.f.h(this.h);
        this.I.removeCallbacksAndMessages(null);
        h(null);
    }
}
