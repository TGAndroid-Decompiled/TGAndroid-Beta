package defpackage;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class n9b {
    public int A;
    public boolean D;
    public final boolean E;
    public float G;
    public v51 H;
    public wqb J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public float P;
    public e5b Q;
    public View R;
    public int c;
    public TL_stories.StoryItem d;
    public boolean l;
    public boolean m;
    public byte n;
    public boolean o;
    public boolean p;
    public int q;
    public boolean r;
    public long s;
    public float t;
    public boolean v;
    public boolean w;
    public long x;
    public int y;
    public int z;
    public boolean a = true;
    public boolean b = true;
    public float e = 1.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 0.0f;
    public float j = 0.0f;
    public boolean k = true;
    public float u = 1.0f;
    public float B = 1.0f;
    public boolean C = false;
    public final RectF F = new RectF();
    public boolean I = false;

    public n9b(wqb wqbVar, boolean z) {
        this.E = z;
        this.J = wqbVar;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        TLRPC.User user;
        TLRPC.TL_recentStory tL_recentStory3;
        boolean z;
        TLRPC.TL_recentStory tL_recentStory4;
        this.R = view;
        z8b P1 = ye7.t1(aec.t0).P1();
        boolean z2 = false;
        if (motionEvent.getAction() == 0) {
            if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
                int i = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                int i2 = aec.t0;
                TLRPC.Chat chat = null;
                if (i > 0) {
                    user = ye7.t1(i2).Y1(Long.valueOf(this.x));
                } else {
                    chat = ye7.t1(i2).N0(Long.valueOf(-this.x));
                    user = null;
                }
                if (c(chat, user)) {
                    z = true;
                } else if (this.r) {
                    z = !P1.h.isEmpty();
                } else {
                    int i3 = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                    int i4 = aec.t0;
                    if (i3 <= 0 ? ye7.t1(i4).P1().J(this.x) || (chat != null && !chat.stories_unavailable && (tL_recentStory3 = chat.stories_max_id) != null && tL_recentStory3.max_id > 0) : ye7.t1(i4).P1().J(this.x) || (user != null && !user.stories_unavailable && (tL_recentStory4 = user.stories_max_id) != null && tL_recentStory4.max_id > 0)) {
                        z2 = true;
                    }
                    z = z2;
                }
                if (this.x != aec.h(aec.t0).n && z) {
                    v51 v51Var = this.H;
                    if (v51Var == null) {
                        this.H = new v51(view, 1.5f, 5.0f);
                    } else {
                        v51Var.a = view;
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    this.H.c(true);
                    this.N = true;
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                    if (this.I) {
                        e5b e5bVar = this.Q;
                        if (e5bVar != null) {
                            hm.r(e5bVar);
                        }
                        e5b e5bVar2 = new e5b(this, view, (byte) 21);
                        this.Q = e5bVar2;
                        hm.d3(e5bVar2, ViewConfiguration.getLongPressTimeout());
                    }
                }
                return this.N;
            }
        }
        if (motionEvent.getAction() == 2 && this.N) {
            if (Math.abs(this.O - motionEvent.getX()) > hm.e || Math.abs(this.P - motionEvent.getY()) > hm.e) {
                v51 v51Var2 = this.H;
                if (v51Var2 != null) {
                    v51Var2.a = view;
                    v51Var2.c(false);
                }
                e5b e5bVar3 = this.Q;
                if (e5bVar3 != null) {
                    hm.r(e5bVar3);
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.N = false;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            v51 v51Var3 = this.H;
            if (v51Var3 != null) {
                v51Var3.a = view;
                v51Var3.c(false);
            }
            if (this.N && motionEvent.getAction() == 1 && !d(this.x)) {
                ye7 t1 = ye7.t1(aec.t0);
                z8b P12 = t1.P1();
                if (this.r) {
                    f(0L);
                } else if (this.x != aec.h(aec.t0).e()) {
                    boolean J = P12.J(this.x);
                    long j = this.x;
                    if (J) {
                        f(j);
                    } else if (j > 0) {
                        TLRPC.User Y1 = t1.Y1(Long.valueOf(j));
                        if (Y1 != null && !Y1.stories_unavailable && (tL_recentStory2 = Y1.stories_max_id) != null && tL_recentStory2.max_id > 0) {
                            new p9b().a(this.x, view, this);
                        }
                    } else {
                        TLRPC.Chat N0 = t1.N0(Long.valueOf(-j));
                        if (N0 != null && !N0.stories_unavailable && (tL_recentStory = N0.stories_max_id) != null && tL_recentStory.max_id > 0) {
                            new p9b().a(this.x, view, this);
                        }
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
            }
            this.N = false;
            e5b e5bVar4 = this.Q;
            if (e5bVar4 != null) {
                hm.r(e5bVar4);
            }
        }
        return this.N;
    }

    public final float b() {
        v51 v51Var = this.H;
        if (v51Var == null) {
            return 1.0f;
        }
        return v51Var.a(0.08f);
    }

    public boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return false;
    }

    public boolean d(long j) {
        return false;
    }

    public void f(long j) {
        i9b i9bVar;
        e Q = LaunchActivity.Q();
        if (Q != null && this.R != null) {
            Q.getOrCreateStoryViewer().getClass();
            ViewParent parent = this.R.getParent();
            if (parent instanceof RecyclerView) {
                i9bVar = i9b.a((u99) parent);
            } else {
                i9bVar = null;
            }
            Q.getOrCreateStoryViewer().H(Q.getContext(), j, i9bVar);
        }
    }

    public final void g() {
        this.H = null;
        this.N = false;
    }

    public void e() {
    }
}
