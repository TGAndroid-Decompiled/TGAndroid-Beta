package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public abstract class rn8 extends FrameLayout {
    public d5d H;
    public float I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public float N;
    public boolean O;
    public zh8 P;
    public int a;
    public PhotoViewer b;
    public LinearLayout c;
    public TextView d;
    public TextView e;
    public dz3 f;
    public ub h;
    public RadialProgressView n;
    public a8 r;
    public String s;
    public ArrayList w;
    public String x;
    public boolean y;

    public final void a(boolean z) {
        zh8 zh8Var = this.P;
        boolean z2 = this.K;
        if (!z) {
            if (z2) {
                nm.i3(zh8Var, 500L);
            }
        } else if (!z2) {
            nm.r(zh8Var);
        }
    }

    public final java.lang.String b(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn8.b(int):java.lang.String");
    }

    public final boolean c() {
        if (this.n.getVisibility() != 0) {
            po8 a = xe3.b().a();
            if (a != null) {
                a.b();
                nm.i3(new nn8(this, (byte) 0), 300L);
                return true;
            }
            this.h.setVisibility(0);
            PhotoViewer photoViewer = this.b;
            if (photoViewer.H != null && photoViewer.j0 != null) {
                photoViewer.W();
                photoViewer.d9.i(photoViewer.H, null, true);
                return true;
            }
        }
        return false;
    }

    public final void d() {
        if (this.K && this.y) {
            g("pauseVideo();");
            this.K = false;
            a(true);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.O) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        if (!this.K && this.y) {
            g("playVideo();");
            this.K = true;
            a(false);
        }
    }

    public final void f(String str) {
        String str2;
        double ceil;
        int videoDuration = getVideoDuration() / 1000;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (videoDuration > 15) {
            String[] split = str.split("\\|");
            String k = h50.k(new StringBuilder(), split[0].split("\\$")[0], "2/");
            String str3 = split[0].split("\\$N")[1];
            if (split.length == 3) {
                str2 = split[2].split("M#")[1];
            } else if (split.length == 2) {
                str2 = split[1].split("t#")[1];
            } else {
                str2 = split[3].split("M#")[1];
            }
            if (videoDuration <= 100) {
                ceil = Math.ceil(videoDuration / 25.0f);
            } else if (videoDuration <= 250) {
                ceil = Math.ceil((videoDuration / 2.0f) / 25.0f);
            } else if (videoDuration <= 500) {
                ceil = Math.ceil((videoDuration / 4.0f) / 25.0f);
            } else if (videoDuration <= 1000) {
                ceil = Math.ceil((videoDuration / 5.0f) / 25.0f);
            } else {
                ceil = Math.ceil((videoDuration / 10.0f) / 25.0f);
            }
            int i = (int) ceil;
            for (int i2 = 0; i2 < i; i2++) {
                Locale locale = Locale.ROOT;
                arrayList.add(k + "M" + i2 + str3 + "&sigh=" + str2);
            }
        }
    }

    public final void g(String str) {
        this.f.evaluateJavascript(str, null);
    }

    public float getBufferedPosition() {
        return this.N;
    }

    public int getCurrentPosition() {
        return this.M;
    }

    public int getEmbedHeight() {
        d5d d5dVar = this.H;
        if (d5dVar != null) {
            return d5dVar.embed_height;
        }
        return 0;
    }

    public int getEmbedWidth() {
        d5d d5dVar = this.H;
        if (d5dVar != null) {
            return d5dVar.embed_width;
        }
        return 0;
    }

    public int getVideoDuration() {
        return this.L;
    }

    public WebView getWebView() {
        return this.f;
    }

    public final void h(long j) {
        boolean z = this.K;
        this.M = (int) j;
        if (z) {
            d();
            nm.i3(new tu(this, j, (byte) 26), 100L);
            return;
        }
        g("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dz3 dz3Var = this.f;
        if (dz3Var.getParent() == this) {
            d5d d5dVar = this.H;
            int i3 = d5dVar.embed_width;
            int i4 = 100;
            if (i3 == 0) {
                i3 = 100;
            }
            int i5 = d5dVar.embed_height;
            if (i5 != 0) {
                i4 = i5;
            }
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            float f = i3;
            float f2 = i4;
            float min = Math.min(size / f, size2 / f2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dz3Var.getLayoutParams();
            int i6 = (int) (f * min);
            layoutParams.width = i6;
            int i7 = (int) (f2 * min);
            layoutParams.height = i7;
            layoutParams.topMargin = (size2 - i7) / 2;
            layoutParams.leftMargin = (size - i6) / 2;
        }
        super.onMeasure(i, i2);
    }

    public void setPlaybackSpeed(float f) {
        this.I = f;
        if (this.n.getVisibility() != 0) {
            if (this.y) {
                g("setPlaybackSpeed(" + f + ");");
                return;
            }
            return;
        }
        this.J = true;
    }

    public void setTouchDisabled(boolean z) {
        this.O = z;
    }
}
