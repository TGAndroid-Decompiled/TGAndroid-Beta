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
public final class v77 extends eq {
    public static final int n0 = 0;
    public final Context H;
    public boolean I;
    public boolean J;
    public long K;
    public final c1 L;
    public RecyclerView M;
    public t77 N;
    public u77 O;
    public HashMap P;
    public h87 Q;
    public HashMap R;
    public boolean S;
    public boolean T;
    public boolean U;
    public ImageButton V;
    public Button W;
    public ImageView X;
    public View Y;
    public ImageView Z;
    public TextView a0;
    public TextView b0;
    public String c0;
    public bb4 d0;
    public final x67 e0;
    public final j87 f;
    public MediaDescriptionCompat f0;
    public m77 g0;
    public final l67 h;
    public Bitmap h0;
    public Uri i0;
    public boolean j0;
    public Bitmap k0;
    public int l0;
    public final boolean m0;
    public b87 n;
    public h87 r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final ArrayList y;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    public v77(android.content.Context r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v77.<init>(android.content.Context):void");
    }

    public final void e(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            h87 h87Var = (h87) list.get(size);
            if (h87Var.d() || !h87Var.g || !h87Var.h(this.n) || this.r == h87Var) {
                list.remove(size);
            }
        }
    }

    public final void f() {
        Bitmap bitmap;
        Uri uri;
        Uri uri2;
        Bitmap bitmap2;
        MediaDescriptionCompat mediaDescriptionCompat = this.f0;
        if (mediaDescriptionCompat == null) {
            uri = null;
            bitmap = null;
        } else {
            bitmap = mediaDescriptionCompat.e;
            uri = mediaDescriptionCompat.f;
        }
        m77 m77Var = this.g0;
        if (m77Var == null) {
            bitmap2 = this.h0;
            uri2 = this.i0;
        } else {
            Bitmap bitmap3 = m77Var.a;
            uri2 = m77Var.b;
            bitmap2 = bitmap3;
        }
        if (bitmap2 == bitmap && (bitmap2 != null || Objects.equals(uri2, uri))) {
            return;
        }
        m77 m77Var2 = this.g0;
        if (m77Var2 != null) {
            m77Var2.cancel(true);
        }
        m77 m77Var3 = new m77(this);
        this.g0 = m77Var3;
        m77Var3.execute(new Void[0]);
    }

    public final void h(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        bb4 bb4Var = this.d0;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        x67 x67Var = this.e0;
        if (bb4Var != null) {
            bb4Var.I(x67Var);
            this.d0 = null;
        }
        if (mediaSessionCompat$Token == null || !this.J) {
            return;
        }
        bb4 bb4Var2 = new bb4(this.H, mediaSessionCompat$Token);
        this.d0 = bb4Var2;
        bb4Var2.z(x67Var);
        MediaMetadata metadata = ((a) this.d0.b).a.getMetadata();
        if (metadata != null) {
            rt rtVar = MediaMetadataCompat.d;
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
        this.f0 = mediaDescriptionCompat;
        f();
        k();
    }

    public final void i(b87 b87Var) {
        if (b87Var != null) {
            if (!this.n.equals(b87Var)) {
                this.n = b87Var;
                if (this.J) {
                    j87 j87Var = this.f;
                    l67 l67Var = this.h;
                    j87Var.h(l67Var);
                    j87Var.a(b87Var, l67Var, 1);
                    l();
                    return;
                }
                return;
            }
            return;
        }
        nn6.k("selector must not be null");
    }

    public final void j() {
        int a;
        Context context = this.H;
        int i = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = mff.a(context);
        }
        if (context.getResources().getBoolean(2131034115)) {
            i = -2;
        }
        getWindow().setLayout(a, i);
        this.h0 = null;
        this.i0 = null;
        f();
        k();
        n();
    }

    public final void k() {
        boolean z;
        CharSequence charSequence;
        Bitmap bitmap;
        if (this.Q == null && !this.S) {
            z = !this.I;
        } else {
            z = true;
        }
        if (z) {
            this.U = true;
            return;
        }
        this.U = false;
        if (!this.r.g() || this.r.d()) {
            dismiss();
        }
        CharSequence charSequence2 = null;
        if (this.j0 && (((bitmap = this.k0) == null || !bitmap.isRecycled()) && this.k0 != null)) {
            this.Z.setVisibility(0);
            this.Z.setImageBitmap(this.k0);
            this.Z.setBackgroundColor(this.l0);
            this.Y.setVisibility(0);
            Bitmap bitmap2 = this.k0;
            RenderScript create = RenderScript.create(this.H);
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
            this.X.setImageBitmap(copy);
        } else {
            Bitmap bitmap3 = this.k0;
            if (bitmap3 != null && bitmap3.isRecycled()) {
                Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.k0);
            }
            this.Z.setVisibility(8);
            this.Y.setVisibility(8);
            this.X.setImageBitmap(null);
        }
        this.j0 = false;
        this.k0 = null;
        this.l0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.f0;
        if (mediaDescriptionCompat == null) {
            charSequence = null;
        } else {
            charSequence = mediaDescriptionCompat.b;
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.f0;
        if (mediaDescriptionCompat2 != null) {
            charSequence2 = mediaDescriptionCompat2.c;
        }
        boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
        TextView textView = this.a0;
        if (!isEmpty) {
            textView.setText(charSequence);
        } else {
            textView.setText(this.c0);
        }
        TextView textView2 = this.b0;
        if (!isEmpty2) {
            textView2.setText(charSequence2);
            this.b0.setVisibility(0);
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
        g87 g87Var = this.r.a;
        j87.b();
        for (h87 h87Var : DesugarCollections.unmodifiableList(g87Var.b)) {
            ah3 b = this.r.b(h87Var);
            if (b != null) {
                x77 x77Var = (x77) b.a;
                if (x77Var != null && x77Var.d) {
                    arrayList2.add(h87Var);
                }
                if (x77Var != null && x77Var.e) {
                    arrayList3.add(h87Var);
                }
            }
        }
        e(arrayList2);
        e(arrayList3);
        n67 n67Var = n67.d;
        Collections.sort(arrayList, n67Var);
        Collections.sort(arrayList2, n67Var);
        Collections.sort(arrayList3, n67Var);
        this.N.G();
    }

    public final void n() {
        boolean z;
        if (this.J) {
            if (SystemClock.uptimeMillis() - this.K >= 300) {
                if (this.Q == null && !this.S) {
                    z = !this.I;
                } else {
                    z = true;
                }
                if (z) {
                    this.T = true;
                    return;
                }
                this.T = false;
                if (!this.r.g() || this.r.d()) {
                    dismiss();
                }
                this.K = SystemClock.uptimeMillis();
                this.N.F();
                return;
            }
            c1 c1Var = this.L;
            c1Var.removeMessages(1);
            c1Var.sendEmptyMessageAtTime(1, this.K + 300);
        }
    }

    public final void o() {
        if (this.T) {
            n();
        }
        if (this.U) {
            k();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        this.f.a(this.n, this.h, 1);
        l();
        h(j87.e());
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(2131492922);
        View decorView = getWindow().getDecorView();
        Context context = this.H;
        if (nff.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        ImageButton imageButton = (ImageButton) findViewById(2131296520);
        this.V = imageButton;
        imageButton.setColorFilter(-1);
        this.V.setOnClickListener(new l77(this, (byte) 0));
        Button button = (Button) findViewById(2131296536);
        this.W = button;
        button.setTextColor(-1);
        this.W.setOnClickListener(new l77(this, (byte) 1));
        this.N = new t77(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296526);
        this.M = recyclerView;
        recyclerView.setAdapter(this.N);
        this.M.setLayoutManager(new ug6());
        this.O = new u77(this);
        this.P = new HashMap();
        this.R = new HashMap();
        this.X = (ImageView) findViewById(2131296528);
        this.Y = findViewById(2131296529);
        this.Z = (ImageView) findViewById(2131296527);
        TextView textView = (TextView) findViewById(2131296531);
        this.a0 = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(2131296530);
        this.b0 = textView2;
        textView2.setTextColor(-1);
        this.c0 = context.getResources().getString(2131689638);
        this.I = true;
        j();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        this.f.h(this.h);
        this.L.removeCallbacksAndMessages(null);
        h(null);
    }
}
