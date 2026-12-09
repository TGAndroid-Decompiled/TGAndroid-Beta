package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.StateSet;
import android.view.View;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.q;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class nwb {
    public static int A;
    public static TextPaint[] A0;
    public static boolean A1;
    public static TextPaint A2;
    public static Drawable A3;
    public static Drawable A4;
    public static final int A5;
    public static final int A6;
    public static final int A7;
    public static final int A8;
    public static final int A9;
    public static final int Aa;
    public static final int Ab;
    public static final int Ac;
    public static final int Ad;
    public static final int Ae;
    public static final int Af;
    public static final int Ag;
    public static final int Ah;
    public static final int Ai;
    public static final int Aj;
    public static final int Ak;
    public static final int Al;
    public static int[] Am;
    public static int B;
    public static TextPaint[] B0;
    public static boolean B1;
    public static TextPaint B2;
    public static Drawable B3;
    public static Drawable B4;
    public static final int B5;
    public static final int B6;
    public static final int B7;
    public static final int B8;
    public static final int B9;
    public static final int Ba;
    public static final int Bb;
    public static final int Bc;
    public static final int Bd;
    public static final int Be;
    public static final int Bf;
    public static final int Bg;
    public static final int Bh;
    public static final int Bi;
    public static final int Bj;
    public static final int Bk;
    public static final int Bl;
    public static final HashSet Bm;
    public static TextPaint C0;
    public static boolean C1;
    public static TextPaint C2;
    public static Drawable C3;
    public static Drawable C4;
    public static final int C5;
    public static final int C6;
    public static final int C7;
    public static final int C8;
    public static final int C9;
    public static final int Ca;
    public static final int Cb;
    public static final int Cc;
    public static final int Cd;
    public static final int Ce;
    public static final int Cf;
    public static final int Cg;
    public static final int Ch;
    public static final int Ci;
    public static final int Cj;
    public static final int Ck;
    public static final int Cl;
    public static int Cm;
    public static TextPaint D0;
    public static int D1;
    public static TextPaint D2;
    public static Drawable D3;
    public static Drawable D4;
    public static final int D5;
    public static final int D6;
    public static final int D7;
    public static final int D8;
    public static final int D9;
    public static final int Da;
    public static final int Db;
    public static final int Dc;
    public static final int Dd;
    public static final int De;
    public static final int Df;
    public static final int Dg;
    public static final int Dh;
    public static final int Di;
    public static final int Dj;
    public static final int Dk;
    public static final int Dl;
    public static final Paint Dm;
    public static TextPaint[] E0;
    public static int E1;
    public static TextPaint E2;
    public static go7 E3;
    public static Drawable E4;
    public static final int E5;
    public static final int E6;
    public static final int E7;
    public static final int E8;
    public static final int E9;
    public static final int Ea;
    public static final int Eb;
    public static final int Ec;
    public static final int Ed;
    public static final int Ee;
    public static final int Ef;
    public static final int Eg;
    public static final int Eh;
    public static final int Ei;
    public static final int Ej;
    public static final int Ek;
    public static final int El;
    public static final Paint Em;
    public static final ArrayList F;
    public static TextPaint F0;
    public static long F1;
    public static TextPaint F2;
    public static Drawable F3;
    public static Drawable F4;
    public static final int F5;
    public static final int F6;
    public static final int F7;
    public static final int F8;
    public static final int F9;
    public static final int Fa;
    public static final int Fb;
    public static final int Fc;
    public static final int Fd;
    public static final int Fe;
    public static final int Ff;
    public static final int Fg;
    public static final int Fh;
    public static final int Fi;
    public static final int Fj;
    public static final int Fk;
    public static final int Fl;
    public static final Paint Fm;
    public static final ArrayList G;
    public static TextPaint[] G0;
    public static boolean G1;
    public static TextPaint G2;
    public static Drawable G3;
    public static final int G5;
    public static final int G6;
    public static final int G7;
    public static final int G8;
    public static final int G9;
    public static final int Ga;
    public static final int Gb;
    public static final int Gc;
    public static final int Gd;
    public static final int Ge;
    public static final int Gf;
    public static final int Gg;
    public static final int Gh;
    public static final int Gi;
    public static final int Gj;
    public static final int Gk;
    public static final int Gl;
    public static final Paint Gm;
    public static final HashMap H;
    public static TextPaint H0;
    public static ia9 H1;
    public static TextPaint H2;
    public static Drawable H3;
    public static final int H5;
    public static final int H6;
    public static final int H7;
    public static final int H8;
    public static final int H9;
    public static final int Ha;
    public static final int Hb;
    public static final int Hc;
    public static final int Hd;
    public static final int He;
    public static final int Hf;
    public static final int Hg;
    public static final int Hh;
    public static final int Hi;
    public static final int Hj;
    public static final int Hk;
    public static final int Hl;
    public static final Paint Hm;
    public static mwb I;
    public static TextPaint I0;
    public static ia9 I1;
    public static TextPaint I2;
    public static Drawable I3;
    public static final int I5;
    public static final int I6;
    public static final int I7;
    public static final int I8;
    public static final int I9;
    public static final int Ia;
    public static final int Ib;
    public static final int Ic;
    public static final int Id;
    public static final int Ie;
    public static final int If;
    public static final int Ig;
    public static final int Ih;
    public static final int Ii;
    public static final int Ij;
    public static final int Ik;
    public static final int Il;
    public static mwb J;
    public static TextPaint J0;
    public static ia9 J1;
    public static TextPaint J2;
    public static Drawable J3;
    public static final int J5;
    public static final int J6;
    public static final int J7;
    public static final int J8;
    public static final int J9;
    public static final int Ja;
    public static final int Jb;
    public static final int Jc;
    public static final int Jd;
    public static final int Je;
    public static final int Jf;
    public static final int Jg;
    public static final int Jh;
    public static final int Ji;
    public static final int Jj;
    public static final int Jk;
    public static final int Jl;
    public static mwb K;
    public static TextPaint K0;
    public static ia9 K1;
    public static TextPaint K2;
    public static Drawable K3;
    public static final int K5;
    public static final int K6;
    public static final int K7;
    public static final int K8;
    public static final int K9;
    public static final int Ka;
    public static final int Kb;
    public static final int Kc;
    public static final int Kd;
    public static final int Ke;
    public static final int Kf;
    public static final int Kg;
    public static final int Kh;
    public static final int Ki;
    public static final int Kj;
    public static final int Kk;
    public static final int Kl;
    public static final mwb L;
    public static TextPaint L0;
    public static ia9 L1;
    public static TextPaint L2;
    public static Drawable L3;
    public static final int L5;
    public static final int L6;
    public static final int L7;
    public static final int L8;
    public static final int L9;
    public static final int La;
    public static final int Lb;
    public static final int Lc;
    public static final int Ld;
    public static final int Le;
    public static final int Lf;
    public static final int Lg;
    public static final int Lh;
    public static final int Li;
    public static final int Lj;
    public static final int Lk;
    public static final int Ll;
    public static mwb M;
    public static TextPaint M0;
    public static ia9 M1;
    public static TextPaint M2;
    public static Drawable M3;
    public static final int M5;
    public static final int M6;
    public static final int M7;
    public static final int M8;
    public static final int M9;
    public static final int Ma;
    public static final int Mb;
    public static final int Mc;
    public static final int Md;
    public static final int Me;
    public static final int Mf;
    public static final int Mg;
    public static final int Mh;
    public static final int Mi;
    public static final int Mj;
    public static final int Mk;
    public static final int Ml;
    public static boolean N;
    public static TextPaint N0;
    public static ia9 N1;
    public static TextPaint N2;
    public static Drawable N3;
    public static final int N5;
    public static final int N6;
    public static final int N7;
    public static final int N8;
    public static final int N9;
    public static final int Na;
    public static final int Nb;
    public static final int Nc;
    public static final int Nd;
    public static final int Ne;
    public static final int Nf;
    public static final int Ng;
    public static final int Nh;
    public static final int Ni;
    public static final int Nj;
    public static final int Nk;
    public static final int Nl;
    public static boolean O;
    public static TextPaint O0;
    public static ia9 O1;
    public static TextPaint O2;
    public static Drawable O3;
    public static Drawable O4;
    public static final int O5;
    public static final int O6;
    public static final int O7;
    public static final int O8;
    public static final int O9;
    public static final int Oa;
    public static final int Ob;
    public static final int Oc;
    public static final int Od;
    public static final int Oe;
    public static final int Of;
    public static final int Og;
    public static final int Oh;
    public static final int Oi;
    public static final int Oj;
    public static final int Ok;
    public static final int Ol;
    public static boolean P;
    public static TextPaint P0;
    public static TextPaint P1;
    public static TextPaint P2;
    public static Drawable P3;
    public static Drawable P4;
    public static final int P5;
    public static final int P6;
    public static final int P7;
    public static final int P8;
    public static final int P9;
    public static final int Pa;
    public static final int Pb;
    public static final int Pc;
    public static final int Pd;
    public static final int Pe;
    public static final int Pf;
    public static final int Pg;
    public static final int Ph;
    public static final int Pi;
    public static final int Pj;
    public static final int Pk;
    public static final int Pl;
    public static boolean Q;
    public static TextPaint Q0;
    public static Drawable Q1;
    public static TextPaint Q2;
    public static Drawable Q3;
    public static Drawable Q4;
    public static final int Q5;
    public static final int Q6;
    public static final int Q7;
    public static final int Q8;
    public static final int Q9;
    public static final int Qa;
    public static final int Qb;
    public static final int Qc;
    public static final int Qd;
    public static final int Qe;
    public static final int Qf;
    public static final int Qg;
    public static final int Qh;
    public static final int Qi;
    public static final int Qj;
    public static final int Qk;
    public static final int Ql;
    public static boolean R;
    public static Drawable R0;
    public static Drawable R1;
    public static TextPaint R2;
    public static Drawable R3;
    public static Drawable R4;
    public static final int R5;
    public static final int R6;
    public static final int R7;
    public static final int R8;
    public static final int R9;
    public static final int Ra;
    public static final int Rb;
    public static final int Rc;
    public static final int Rd;
    public static final int Re;
    public static final int Rf;
    public static final int Rg;
    public static final int Rh;
    public static final int Ri;
    public static final int Rj;
    public static final int Rk;
    public static final int Rl;
    public static int S;
    public static Drawable S0;
    public static Paint S1;
    public static TextPaint S2;
    public static Drawable S3;
    public static final int S5;
    public static final int S6;
    public static final int S7;
    public static final int S8;
    public static final int S9;
    public static final int Sa;
    public static final int Sb;
    public static final int Sc;
    public static final int Sd;
    public static final int Se;
    public static final int Sf;
    public static final int Sg;
    public static final int Sh;
    public static final int Si;
    public static final int Sj;
    public static final int Sk;
    public static final int Sl;
    public static int T;
    public static Drawable T0;
    public static Paint T1;
    public static TextPaint T2;
    public static Drawable T3;
    public static final int T5;
    public static final int T6;
    public static final int T7;
    public static final int T8;
    public static final int T9;
    public static final int Ta;
    public static final int Tb;
    public static final int Tc;
    public static final int Td;
    public static final int Te;
    public static final int Tf;
    public static final int Tg;
    public static final int Th;
    public static final int Ti;
    public static final int Tj;
    public static final int Tk;
    public static final int Tl;
    public static long U;
    public static Drawable U0;
    public static Paint U1;
    public static TextPaint U2;
    public static Drawable U3;
    public static final int U5;
    public static final int U6;
    public static final int U7;
    public static final int U8;
    public static final int U9;
    public static final int Ua;
    public static final int Ub;
    public static final int Uc;
    public static final int Ud;
    public static final int Ue;
    public static final int Uf;
    public static final int Ug;
    public static final int Uh;
    public static final int Ui;
    public static final int Uj;
    public static final int Uk;
    public static final int Ul;
    public static boolean V;
    public static Drawable V0;
    public static Paint V1;
    public static TextPaint V2;
    public static Drawable V3;
    public static Drawable V4;
    public static final int V5;
    public static final int V6;
    public static final int V7;
    public static final int V8;
    public static final int V9;
    public static final int Va;
    public static final int Vb;
    public static final int Vc;
    public static final int Vd;
    public static final int Ve;
    public static final int Vf;
    public static final int Vg;
    public static final int Vh;
    public static final int Vi;
    public static final int Vj;
    public static final int Vk;
    public static final int Vl;
    public static int W;
    public static go7 W0;
    public static Paint W1;
    public static TextPaint W2;
    public static Drawable W3;
    public static Drawable W4;
    public static final int W5;
    public static final int W6;
    public static final int W7;
    public static final int W8;
    public static final int W9;
    public static final int Wa;
    public static final int Wb;
    public static final int Wc;
    public static final int Wd;
    public static final int We;
    public static final int Wf;
    public static final int Wg;
    public static final int Wh;
    public static final int Wi;
    public static final int Wj;
    public static final int Wk;
    public static final int Wl;
    public static Bitmap X;
    public static Drawable X0;
    public static Paint X1;
    public static TextPaint X2;
    public static Drawable X3;
    public static Drawable X4;
    public static final int X5;
    public static final int X6;
    public static final int X7;
    public static final int X8;
    public static final int X9;
    public static final int Xa;
    public static final int Xb;
    public static final int Xc;
    public static final int Xd;
    public static final int Xe;
    public static final int Xf;
    public static final int Xg;
    public static final int Xh;
    public static final int Xi;
    public static final int Xj;
    public static final int Xk;
    public static final int Xl;
    public static BitmapShader Y;
    public static Drawable Y0;
    public static Paint Y1;
    public static TextPaint Y2;
    public static Drawable Y3;
    public static Drawable Y4;
    public static final int Y5;
    public static final int Y6;
    public static final int Y7;
    public static final int Y8;
    public static final int Y9;
    public static final int Ya;
    public static final int Yb;
    public static final int Yc;
    public static final int Yd;
    public static final int Ye;
    public static final int Yf;
    public static final int Yg;
    public static final int Yh;
    public static final int Yi;
    public static final int Yj;
    public static final int Yk;
    public static final int Yl;
    public static Matrix Z;
    public static Drawable Z0;
    public static Paint Z1;
    public static TextPaint Z2;
    public static Drawable Z3;
    public static final int Z5;
    public static final int Z6;
    public static final int Z7;
    public static final int Z8;
    public static final int Z9;
    public static final int Za;
    public static final int Zb;
    public static final int Zc;
    public static final int Zd;
    public static final int Ze;
    public static final int Zf;
    public static final int Zg;
    public static final int Zh;
    public static final int Zi;
    public static final int Zj;
    public static final int Zk;
    public static final int Zl;
    public static int a0;
    public static Drawable a1;
    public static Paint a2;
    public static TextPaint a3;
    public static Drawable a4;
    public static final int a6;
    public static final int a7;
    public static final int a8;
    public static final int a9;
    public static final int aa;
    public static final int ab;
    public static final int ac;
    public static final int ad;
    public static final int ae;
    public static final int af;
    public static final int ag;
    public static final int ah;
    public static final int ai;
    public static final int aj;
    public static final int ak;
    public static final int al;
    public static final int am;
    public static boolean b;
    public static int b0;
    public static Drawable b1;
    public static Paint b2;
    public static TextPaint b3;
    public static Drawable b4;
    public static Drawable b5;
    public static final int b6;
    public static final int b7;
    public static final int b8;
    public static final int b9;
    public static final int ba;
    public static final int bb;
    public static final int bc;
    public static final int bd;
    public static final int be;
    public static final int bf;
    public static final int bg;
    public static final int bh;
    public static final int bi;
    public static final int bj;
    public static final int bk;
    public static final int bl;
    public static final HashMap bm;
    public static int c0;
    public static Drawable c1;
    public static Paint c2;
    public static TextPaint c3;
    public static Drawable c4;
    public static Drawable c5;
    public static final int c6;
    public static final int c7;
    public static final int c8;
    public static final int c9;
    public static final int ca;
    public static final int cb;
    public static final int cc;
    public static final int cd;
    public static final int ce;
    public static final int cf;
    public static final int cg;
    public static final int ch;
    public static final int ci;
    public static final int cj;
    public static final int ck;
    public static final int cl;
    public static final HashMap cm;
    public static fx6 d;
    public static Drawable d0;
    public static Drawable d1;
    public static Paint d2;
    public static TextPaint d3;
    public static Drawable d4;
    public static w50 d5;
    public static final int d6;
    public static final int d7;
    public static final int d8;
    public static final int d9;
    public static final int da;
    public static final int db;
    public static final int dc;
    public static final int dd;
    public static final int de;
    public static final int df;
    public static final int dg;
    public static final int dh;
    public static final int di;
    public static final int dj;
    public static final int dk;
    public static final int dl;
    public static final HashMap dm;
    public static SensorManager e;
    public static Drawable e0;
    public static Drawable e1;
    public static Paint e2;
    public static TextPaint e3;
    public static Drawable e4;
    public static HashMap e5;
    public static final int e6;
    public static final int e7;
    public static final int e8;
    public static final int e9;
    public static final int ea;
    public static final int eb;
    public static final int ec;
    public static final int ed;
    public static final int ee;
    public static final int ef;
    public static final int eg;
    public static final int eh;
    public static final int ei;
    public static final int ej;
    public static final int ek;
    public static final int el;
    public static final HashMap em;
    public static Sensor f;
    public static int f0;
    public static v1a f1;
    public static Paint f2;
    public static TextPaint f3;
    public static Drawable f4;
    public static final int f5;
    public static final int f6;
    public static final int f7;
    public static final int f8;
    public static final int f9;
    public static final int fa;
    public static final int fb;
    public static final int fc;
    public static final int fd;
    public static final int fe;
    public static final int ff;
    public static final int fg;
    public static final int fh;
    public static final int fi;
    public static final int fj;
    public static final int fk;
    public static final int fl;
    public static final int[] fm;
    public static boolean g;
    public static String g0;
    public static v1a g1;
    public static Paint g2;
    public static TextPaint g3;
    public static Drawable g4;
    public static final int g5;
    public static final int g6;
    public static final int g7;
    public static final int g8;
    public static final int g9;
    public static final int ga;
    public static final int gb;
    public static final int gc;
    public static final int gd;
    public static final int ge;
    public static final int gf;
    public static final int gg;
    public static final int gh;
    public static final int gi;
    public static final int gj;
    public static final int gk;
    public static final int gl;
    public static final SparseIntArray gm;
    public static boolean h0;
    public static v1a h1;
    public static Paint h2;
    public static Drawable h3;
    public static Drawable h4;
    public static final int h5;
    public static final int h6;
    public static final int h7;
    public static final int h8;
    public static final int h9;
    public static final int ha;
    public static final int hb;
    public static final int hc;
    public static final int hd;
    public static final int he;
    public static final int hf;
    public static final int hg;
    public static final int hh;
    public static final int hi;
    public static final int hj;
    public static final int hk;
    public static final int hl;
    public static final HashSet hm;
    public static long i;
    public static boolean i0;
    public static Drawable i1;
    public static Paint i2;
    public static Drawable i3;
    public static Drawable i4;
    public static final int i5;
    public static final int i6;
    public static final int i7;
    public static final int i8;
    public static final int i9;
    public static final int ia;
    public static final int ib;
    public static final int ic;
    public static final int id;
    public static final int ie;
    public static final int ig;
    public static final int ih;
    public static final int ii;
    public static final int ij;
    public static final int ik;
    public static final int il;
    public static SparseIntArray im;
    public static boolean j;
    public static Paint j0;
    public static Drawable j1;
    public static Paint j2;
    public static Drawable j3;
    public static Drawable j4;
    public static final int j5;
    public static final int j6;
    public static final int j7;
    public static final int j8;
    public static final int j9;
    public static final int ja;
    public static final int jb;
    public static final int jc;
    public static final int jd;
    public static final int je;
    public static final int jf;
    public static final int jg;
    public static final int jh;
    public static final int ji;
    public static final int jj;
    public static final int jk;
    public static final int jl;
    public static SparseIntArray jm;
    public static boolean k;
    public static Paint k0;
    public static Drawable k1;
    public static Paint k2;
    public static jx9 k3;
    public static Drawable k4;
    public static final int k5;
    public static final int k6;
    public static final int k7;
    public static final int k8;
    public static final int k9;
    public static final int ka;
    public static final int kb;
    public static final int kc;
    public static final int kd;
    public static final int ke;
    public static final int kf;
    public static final int kg;
    public static final int kh;
    public static final int ki;
    public static final int kj;
    public static final int kk;
    public static final int kl;
    public static SparseIntArray km;
    public static Paint l0;
    public static Drawable l1;
    public static Paint l2;
    public static Drawable l3;
    public static Drawable l4;
    public static final int l5;
    public static final int l6;
    public static final int l7;
    public static final int l8;
    public static final int l9;
    public static final int la;
    public static final int lb;
    public static final int lc;
    public static final int ld;
    public static final int le;
    public static final int lf;
    public static final int lg;
    public static final int lh;
    public static final int li;
    public static final int lj;
    public static final int lk;
    public static final int ll;
    public static boolean lm;
    public static Paint m0;
    public static Drawable m1;
    public static Paint m2;
    public static n97 m3;
    public static Drawable m4;
    public static final int m5;
    public static final int m6;
    public static final int m7;
    public static final int m8;
    public static final int m9;
    public static final int ma;
    public static final int mb;
    public static final int mc;
    public static final int md;
    public static final int me;
    public static final int mf;
    public static final int mg;
    public static final int mh;
    public static final int mi;
    public static final int mj;
    public static final int mk;
    public static final int ml;
    public static final ThreadLocal mm;
    public static Paint n0;
    public static Drawable n1;
    public static Paint n2;
    public static n97 n3;
    public static Drawable n4;
    public static final int n5;
    public static final int n6;
    public static final int n7;
    public static final int n8;
    public static final int n9;
    public static final int na;
    public static final int nb;
    public static final int nc;
    public static final int nd;
    public static final int ne;
    public static final int nf;
    public static final int ng;
    public static final int nh;
    public static final int ni;
    public static final int nj;
    public static final int nk;
    public static final int nl;
    public static final ThreadLocal nm;
    public static int o;
    public static Paint o0;
    public static Drawable o1;
    public static TextPaint o2;
    public static n97 o3;
    public static Drawable o4;
    public static final int o5;
    public static final int o6;
    public static final int o7;
    public static final int o8;
    public static final int o9;
    public static final int oa;
    public static final int ob;
    public static final int oc;
    public static final int od;
    public static final int oe;
    public static final int of;
    public static final int og;
    public static final int oh;
    public static final int oi;
    public static final int oj;
    public static final int ok;
    public static final int ol;
    public static final ThreadLocal om;
    public static boolean p;
    public static Paint p0;
    public static Drawable p1;
    public static TextPaint p2;
    public static n97 p3;
    public static Drawable p4;
    public static final int p5;
    public static final int p6;
    public static final int p7;
    public static final int[] p8;
    public static final int p9;
    public static final int pa;
    public static final int pb;
    public static final int pc;
    public static final int pd;
    public static final int pe;
    public static final int pf;
    public static final int pg;
    public static final int ph;
    public static final int pi;
    public static final int pj;
    public static final int pk;
    public static final int pl;
    public static final ThreadLocal pm;
    public static float q;
    public static Drawable q1;
    public static TextPaint q2;
    public static n97 q3;
    public static Drawable q4;
    public static final int q5;
    public static final int q6;
    public static final int q7;
    public static final int[] q8;
    public static final int q9;
    public static final int qa;
    public static final int qb;
    public static final int qc;
    public static final int qd;
    public static final int qe;
    public static final int qf;
    public static final int qg;
    public static final int qh;
    public static final int qi;
    public static final int qj;
    public static final int[] qk;
    public static final int ql;
    public static final ThreadLocal qm;
    public static int r;
    public static Drawable r0;
    public static Drawable r1;
    public static TextPaint r2;
    public static n97 r3;
    public static Drawable r4;
    public static final int r5;
    public static final int r6;
    public static final int r7;
    public static final int[] r8;
    public static final int r9;
    public static final int ra;
    public static final int rb;
    public static final int rc;
    public static final int rd;
    public static final int re;
    public static final int rf;
    public static final int rg;
    public static final int rh;
    public static final int ri;
    public static final int rj;
    public static final int rk;
    public static final int rl;
    public static q rm;
    public static int s;
    public static Paint s0;
    public static Drawable s1;
    public static TextPaint s2;
    public static n97 s3;
    public static Drawable s4;
    public static final int s5;
    public static final int s6;
    public static final int s7;
    public static final int s8;
    public static final int s9;
    public static final int sa;
    public static final int sb;
    public static final int sc;
    public static final int sd;
    public static final int se;
    public static final int sf;
    public static final int sg;
    public static final int sh;
    public static final int si;
    public static final int sj;
    public static final int sk;
    public static final int sl;
    public static kv9 sm;
    public static int t;
    public static Paint t0;
    public static Drawable t1;
    public static TextPaint t2;
    public static n97 t3;
    public static Drawable t4;
    public static final int t5;
    public static final int t6;
    public static final int t7;
    public static final int t8;
    public static final int t9;
    public static final int ta;
    public static final int tb;
    public static final int tc;
    public static final int td;
    public static final int te;
    public static final int tf;
    public static final int tg;
    public static final int th;
    public static final int ti;
    public static final int tj;
    public static final int tk;
    public static final int tl;
    public static Method tm;
    public static int u;
    public static Paint u0;
    public static ia9 u1;
    public static TextPaint u2;
    public static Drawable u4;
    public static final int u5;
    public static final int u6;
    public static final int u7;
    public static final int u8;
    public static final int u9;
    public static final int ua;
    public static final int ub;
    public static final int uc;
    public static final int ud;
    public static final int ue;
    public static final int uf;
    public static final int ug;
    public static final int uh;
    public static final int ui;
    public static final int uj;
    public static final int uk;
    public static final int ul;
    public static int um;
    public static int v;
    public static Paint v0;
    public static ia9 v1;
    public static TextPaint v2;
    public static PorterDuffColorFilter v3;
    public static Drawable v4;
    public static final int v5;
    public static final int v6;
    public static final int v7;
    public static final int v8;
    public static final int v9;
    public static final int va;
    public static final int vb;
    public static final int vc;
    public static final int vd;
    public static final int ve;
    public static final int vf;
    public static final int vg;
    public static final int vh;
    public static final int vi;
    public static final int vj;
    public static final int vk;
    public static final int vl;
    public static float[] vm;
    public static String w;
    public static Paint w0;
    public static ia9 w1;
    public static TextPaint w2;
    public static PorterDuffColorFilter w3;
    public static Drawable w4;
    public static final int w5;
    public static final int w6;
    public static final int w7;
    public static final int w8;
    public static final int w9;
    public static final int wa;
    public static final int wb;
    public static final int wc;
    public static final int wd;
    public static final int we;
    public static final int wf;
    public static final int wg;
    public static final int wh;
    public static final int wi;
    public static final int wj;
    public static final int wk;
    public static final int[] wl;
    public static final zvb wm;
    public static double x;
    public static Paint x0;
    public static ia9 x1;
    public static TextPaint x2;
    public static k98 x3;
    public static Drawable x4;
    public static final int x5;
    public static final int x6;
    public static final int x7;
    public static final int x8;
    public static final int x9;
    public static final int xa;
    public static final int xb;
    public static final int xc;
    public static final int xd;
    public static final int xe;
    public static final int xf;
    public static final int xg;
    public static final int xh;
    public static final int xi;
    public static final int xj;
    public static final int xk;
    public static final int xl;
    public static final int[] xm;
    public static double y;
    public static Paint y0;
    public static ia9 y1;
    public static TextPaint[] y2;
    public static Drawable y3;
    public static Drawable y4;
    public static final int y5;
    public static final int y6;
    public static final int y7;
    public static final int y8;
    public static final int y9;
    public static final int ya;
    public static final int yb;
    public static final int yc;
    public static final int yd;
    public static final int ye;
    public static final int yf;
    public static final int yg;
    public static final int yh;
    public static final int yi;
    public static final int yj;
    public static final int yk;
    public static final int yl;
    public static WeakReference ym;
    public static Paint z0;
    public static ia9 z1;
    public static TextPaint z2;
    public static Drawable z3;
    public static Drawable z4;
    public static final int z5;
    public static final int z6;
    public static final int z7;
    public static final int z8;
    public static final int z9;
    public static final int za;
    public static final int zb;
    public static final int zc;
    public static final int zd;
    public static final int ze;
    public static final int zf;
    public static final int zg;
    public static final int zh;
    public static final int zi;
    public static final int zj;
    public static final int zk;
    public static final int zl;
    public static Bitmap zm;
    public static final int a = vo2.o(-16777216, 27);
    public static final Object c = new Object();
    public static float h = 1.0f;
    public static final pw l = new pw((byte) 11);
    public static final pw m = new pw((byte) 12);
    public static final byte n = 99;
    public static final Paint z = new Paint(1);
    public static final boolean[] C = new boolean[4];
    public static final int[] D = new int[4];
    public static final long[] E = new long[4];
    public static final Drawable[] q0 = new Drawable[25];
    public static final oab[] u3 = new oab[6];
    public static final Drawable[] G4 = new Drawable[2];
    public static final Drawable[] H4 = new Drawable[2];
    public static final Drawable[] I4 = new Drawable[2];
    public static final Drawable[] J4 = new Drawable[2];
    public static final Drawable[] K4 = new Drawable[2];
    public static final Drawable[] L4 = new Drawable[2];
    public static final Drawable[] M4 = new Drawable[2];
    public static final Drawable[] N4 = new Drawable[2];
    public static final Drawable[] S4 = new Drawable[2];
    public static final Drawable[] T4 = new Drawable[2];
    public static final Drawable[][] U4 = (Drawable[][]) Array.newInstance(Drawable.class, 5, 2);
    public static Path[] Z4 = new Path[2];
    public static Path[] a5 = new Path[3];

    static {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwb.<clinit>():void");
    }

    public static void A() {
        if (o != 2) {
            if (k) {
                k = false;
                bm.r(m);
            }
            if (j) {
                j = false;
                bm.r(l);
            }
            if (g) {
                h = 1.0f;
                e.unregisterListener(wm, f);
                g = false;
                if (o21.a) {
                    mf4.b("light sensor unregistered");
                }
            }
        }
    }

    public static android.graphics.drawable.Drawable A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwb.A0():android.graphics.drawable.Drawable");
    }

    public static void A1(int i10, int i11, boolean z10) {
        int i12 = s8;
        int i13 = a7;
        int i14 = He;
        int i15 = Ge;
        int i16 = Fe;
        int i17 = Ee;
        if (i10 == i17 || i10 == i16 || i10 == i15 || i10 == i14 || i10 == d6 || i10 == i13 || i10 == i12 || i10 == M8) {
            i11 |= -16777216;
        }
        SparseIntArray sparseIntArray = jm;
        if (z10) {
            sparseIntArray.delete(i10);
        } else {
            sparseIntArray.put(i10, i11);
        }
        if (i10 == yd) {
            g(d0);
        } else if (i10 != cd && i10 != dd) {
            if (i10 != i17 && i10 != i16 && i10 != i15 && i10 != i14 && i10 != Ie) {
                int i18 = dv7.w4;
                if (i10 == i12) {
                    dv7.e().k(i18, new Object[0]);
                    return;
                } else if (i10 == i13 && Build.VERSION.SDK_INT >= 26) {
                    dv7.e().k(i18, new Object[0]);
                    return;
                } else {
                    return;
                }
            }
            u1(true);
        } else {
            h();
        }
    }

    public static int B(mwb mwbVar, int i10, int i11) {
        int i12;
        if (i10 != 0 && (i12 = mwbVar.Y) != 0 && i10 != i12 && (!mwbVar.T || mwbVar.Z != n)) {
            float[] O02 = O0(3);
            float[] O03 = O0(4);
            Color.colorToHSV(mwbVar.Y, O02);
            Color.colorToHSV(i10, O03);
            return D(O02, O03, i11, mwbVar.o(), i11);
        }
        return i11;
    }

    public static String B0() {
        mwb mwbVar = J;
        if (mwbVar == null) {
            return "";
        }
        String l10 = mwbVar.l();
        if (l10.toLowerCase().endsWith(".attheme")) {
            return l10.substring(0, l10.lastIndexOf(46));
        }
        return l10;
    }

    public static void B1(Drawable drawable, int i10, boolean z10) {
        Drawable drawable2;
        if (!(drawable instanceof zo2)) {
            return;
        }
        if (z10) {
            drawable2 = ((zo2) drawable).b;
        } else {
            drawable2 = ((zo2) drawable).a;
        }
        if (drawable2 instanceof ColorDrawable) {
            ((ColorDrawable) drawable2).setColor(i10);
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static int C(boolean z10, int i10, int i11, int i12, int i13) {
        float[] O02 = O0(3);
        float[] O03 = O0(4);
        Color.colorToHSV(i10, O02);
        Color.colorToHSV(i11, O03);
        return D(O02, O03, i12, z10, i13);
    }

    public static mwb C0() {
        mwb mwbVar = K;
        if (mwbVar != null) {
            return mwbVar;
        }
        return L;
    }

    public static void C1(int i10, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof oab) {
            ((oab) drawable).b(i10);
        } else if (drawable instanceof go7) {
            ((go7) drawable).a(i10);
        } else if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i10);
        } else if (drawable instanceof v1a) {
            ((v1a) drawable).b(i10);
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static int D(float[] fArr, float[] fArr2, int i10, boolean z10, int i11) {
        int min;
        int min2;
        float[] fArr3 = vm;
        if (fArr3 == null) {
            fArr3 = new float[3];
            vm = fArr3;
        }
        Color.colorToHSV(i10, fArr3);
        int i12 = 0;
        float f10 = fArr3[0];
        float f11 = fArr[0];
        float f12 = f10 - f11;
        if (f12 <= 0.0f) {
            f12 = -f12;
        }
        float f13 = (f10 - f11) - 360.0f;
        if (f13 <= 0.0f) {
            f13 = -f13;
        }
        if (Math.min(f12, f13) > 30.0f) {
            return i11;
        }
        float min3 = Math.min((fArr3[1] * 1.5f) / fArr[1], 1.0f);
        fArr3[0] = (fArr3[0] + fArr2[0]) - fArr[0];
        fArr3[1] = (fArr3[1] * fArr2[1]) / fArr[1];
        fArr3[2] = (((min3 * fArr2[2]) / fArr[2]) + (1.0f - min3)) * fArr3[2];
        int HSVToColor = Color.HSVToColor(Color.alpha(i10), fArr3);
        float B10 = bm.B(i10);
        float B11 = bm.B(HSVToColor);
        if (z10) {
            if (B10 <= B11) {
                return HSVToColor;
            }
        } else if (B10 >= B11) {
            return HSVToColor;
        }
        float d10 = j07.d(0.39999998f, B10, B11, 0.6f);
        int red = (int) (Color.red(HSVToColor) * d10);
        int green = (int) (Color.green(HSVToColor) * d10);
        int blue = (int) (Color.blue(HSVToColor) * d10);
        if (red < 0) {
            min = 0;
        } else {
            min = Math.min(red, 255);
        }
        if (green < 0) {
            min2 = 0;
        } else {
            min2 = Math.min(green, 255);
        }
        if (blue >= 0) {
            i12 = Math.min(blue, 255);
        }
        return Color.argb(Color.alpha(HSVToColor), min, min2, i12);
    }

    public static int D0(int i10) {
        int indexOfKey = im.indexOfKey(i10);
        if (indexOfKey < 0) {
            return 0;
        }
        int valueAt = im.valueAt(indexOfKey);
        lwb i11 = I.i(false);
        if (i11 == null) {
            return 0;
        }
        float[] O02 = O0(1);
        float[] O03 = O0(2);
        Color.colorToHSV(I.Y, O02);
        Color.colorToHSV(i11.c, O03);
        return D(O02, O03, valueAt, I.o(), valueAt);
    }

    public static void D1(int i10, Drawable drawable) {
        C1(x0(null, i10, false), drawable);
    }

    public static void E(boolean z10) {
        if (M == null && !N) {
            if (!z10 && T > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = elapsedRealtime - U;
                U = elapsedRealtime;
                int i10 = (int) (T - j10);
                T = i10;
                if (i10 > 0) {
                    return;
                }
            }
            boolean z11 = false;
            if (z10) {
                if (k) {
                    k = false;
                    bm.r(m);
                }
                if (j) {
                    j = false;
                    bm.r(l);
                }
            }
            A();
            int s12 = s1();
            if (s12 != 0) {
                if (s12 == 2) {
                    z11 = true;
                }
                l(z11);
            }
            if (z10) {
                i = 0L;
            }
        }
    }

    public static int E0(int i10) {
        int i11 = fm[i10];
        if (i11 == 0) {
            int i12 = gm.get(i10, -1);
            if (i12 != -1) {
                return E0(i12);
            }
            if ((i10 < qb || i10 >= xb) && i10 != D9 && i10 != N9 && i10 != E9 && i10 != Ge && i10 != He) {
                return -65536;
            }
            return 0;
        }
        return i11;
    }

    public static void E1(Drawable drawable, int i10, boolean z10) {
        Drawable N02;
        if (drawable instanceof StateListDrawable) {
            try {
                if (z10) {
                    N02 = N0(0, drawable);
                } else {
                    N02 = N0(1, drawable);
                }
                if (N02 instanceof ShapeDrawable) {
                    ((ShapeDrawable) N02).getPaint().setColor(i10);
                } else {
                    N02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void F(boolean z10) {
        mwb mwbVar;
        int i10;
        if (A == 0) {
            if (z10 || Math.abs((System.currentTimeMillis() / 1000) - B) >= 3600) {
                for (int i11 = 0; i11 < 2; i11++) {
                    if (i11 == 0) {
                        mwbVar = K;
                    } else {
                        mwbVar = J;
                    }
                    if (mwbVar != null && njc.h(mwbVar.F).o()) {
                        lwb i12 = mwbVar.i(false);
                        TLRPC.TL_theme tL_theme = mwbVar.G;
                        if (tL_theme != null) {
                            i10 = mwbVar.F;
                        } else if (i12 != null && (tL_theme = i12.r) != null) {
                            i10 = njc.t0;
                        }
                        if (tL_theme.document != null) {
                            A++;
                            TL_account.getTheme gettheme = new TL_account.getTheme();
                            gettheme.document_id = tL_theme.document.id;
                            gettheme.format = "android";
                            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                            tL_inputTheme.access_hash = tL_theme.access_hash;
                            tL_inputTheme.id = tL_theme.id;
                            gettheme.theme = tL_inputTheme;
                            ConnectionsManager.getInstance(i10).sendRequest(gettheme, new ov8(i12, mwbVar, tL_theme, (byte) 27));
                        }
                    }
                }
            }
        }
    }

    public static q F0() {
        q qVar = rm;
        if (qVar == null) {
            q qVar2 = new q();
            rm = qVar2;
            return qVar2;
        }
        return qVar;
    }

    public static void F1(pg0 pg0Var, float f10, float f11, float f12, float f13) {
        if (js8.A(pg0Var)) {
            int numberOfLayers = pg0Var.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable = pg0Var.getDrawable(i10);
                if (drawable instanceof jwb) {
                    jwb jwbVar = (jwb) drawable;
                    float[] fArr = jwbVar.b;
                    float M10 = bm.M(f10);
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = bm.M(f11);
                    fArr[3] = M11;
                    fArr[2] = M11;
                    float M12 = bm.M(f12);
                    fArr[5] = M12;
                    fArr[4] = M12;
                    float M13 = bm.M(f13);
                    fArr[7] = M13;
                    fArr[6] = M13;
                    jwbVar.c = true;
                    jwbVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static void G(SparseIntArray sparseIntArray, mwb mwbVar) {
        if (mwbVar != null && mwbVar.k0 == -1) {
            int i10 = d6;
            if (vo2.h(vo2.f(0.5f, H0(sparseIntArray, i10), H0(sparseIntArray, i10))) < 0.5d) {
                mwbVar.k0 = 1;
            } else {
                mwbVar.k0 = 0;
            }
        }
    }

    public static int G0(int i10) {
        return x0(null, i10, true);
    }

    public static void G1(pg0 pg0Var, int i10, int i11) {
        if (js8.A(pg0Var)) {
            int numberOfLayers = pg0Var.getNumberOfLayers();
            for (int i12 = 0; i12 < numberOfLayers; i12++) {
                Drawable drawable = pg0Var.getDrawable(i12);
                if (drawable instanceof jwb) {
                    jwb jwbVar = (jwb) drawable;
                    float f10 = i10;
                    float f11 = i11;
                    float[] fArr = jwbVar.b;
                    float M10 = bm.M(f10);
                    fArr[3] = M10;
                    fArr[2] = M10;
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = bm.M(f11);
                    fArr[7] = M11;
                    fArr[6] = M11;
                    fArr[5] = M11;
                    fArr[4] = M11;
                    jwbVar.c = true;
                    jwbVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static defpackage.ao2 H(defpackage.mwb r18, defpackage.hwb r19, android.util.SparseIntArray r20, java.lang.String r21, java.lang.String r22, int r23, int r24, int r25, boolean r26, boolean r27, boolean r28, boolean r29, org.telegram.tgnet.TLRPC.Document r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwb.H(mwb, hwb, android.util.SparseIntArray, java.lang.String, java.lang.String, int, int, int, boolean, boolean, boolean, boolean, org.telegram.tgnet.TLRPC$Document, boolean):ao2");
    }

    public static int H0(SparseIntArray sparseIntArray, int i10) {
        int indexOfKey = sparseIntArray.indexOfKey(i10);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        return fm[i10];
    }

    public static boolean H1(Drawable drawable, int i10, boolean z10) {
        Drawable N02;
        boolean z11;
        boolean z12 = true;
        if (drawable instanceof StateListDrawable) {
            try {
                if (z10) {
                    Drawable N03 = N0(0, drawable);
                    if (N03 instanceof ShapeDrawable) {
                        if (((ShapeDrawable) N03).getPaint().getColor() == i10) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        try {
                            ((ShapeDrawable) N03).getPaint().setColor(i10);
                        } catch (Throwable unused) {
                            return z11;
                        }
                    } else {
                        N03.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                        z11 = false;
                    }
                    N02 = N0(1, drawable);
                } else {
                    N02 = N0(2, drawable);
                    z11 = false;
                }
                if (N02 instanceof ShapeDrawable) {
                    if (((ShapeDrawable) N02).getPaint().getColor() == i10 && !z11) {
                        z12 = false;
                    }
                    try {
                        ((ShapeDrawable) N02).getPaint().setColor(i10);
                        return z12;
                    } catch (Throwable unused2) {
                        return z12;
                    }
                }
                N02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                return z11;
            } catch (Throwable unused3) {
                return false;
            }
        }
        if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            if (z10) {
                rippleDrawable.setColor(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}));
                return false;
            } else if (rippleDrawable.getNumberOfLayers() > 0) {
                Drawable drawable2 = rippleDrawable.getDrawable(0);
                if (drawable2 instanceof ShapeDrawable) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) drawable2;
                    if (shapeDrawable.getPaint().getColor() == i10) {
                        z12 = false;
                    }
                    shapeDrawable.getPaint().setColor(i10);
                    return z12;
                }
                drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
            }
        }
        return false;
    }

    public static ao2 I(mwb mwbVar, SparseIntArray sparseIntArray, String str, int i10, boolean z10) {
        boolean z11;
        String str2;
        boolean z12;
        float f10;
        float f11;
        if (mwbVar.T && mwbVar.Z == n) {
            z11 = true;
        } else {
            z11 = false;
        }
        lwb i11 = mwbVar.i(false);
        if (i11 != null) {
            str2 = i11.o;
        } else {
            str2 = null;
        }
        if (i11 != null && i11.q) {
            z12 = true;
        } else {
            z12 = false;
        }
        hwb hwbVar = mwbVar.j0;
        if (hwbVar != null) {
            f11 = hwbVar.k;
        } else if (i11 != null) {
            f11 = i11.p;
        } else {
            f10 = mwbVar.E;
            return H(mwbVar, hwbVar, sparseIntArray, str2, str, im.get(g5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
        }
        f10 = f11 * 100.0f;
        return H(mwbVar, hwbVar, sparseIntArray, str2, str, im.get(g5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
    }

    public static pg0 I0(int i10, int i11) {
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{(i11 & 16777215) | 419430400}), null, b0(i10, -1));
    }

    public static void I1(mwb mwbVar, lwb lwbVar, TLRPC.TL_theme tL_theme, int i10, boolean z10) {
        TLRPC.ThemeSettings themeSettings;
        String str;
        boolean z11;
        TLRPC.WallPaperSettings wallPaperSettings;
        boolean z12;
        if (tL_theme != null) {
            if (tL_theme.settings.size() > 0) {
                themeSettings = tL_theme.settings.get(0);
            } else {
                themeSettings = null;
            }
            HashMap hashMap = H;
            if (themeSettings != null) {
                if (mwbVar == null) {
                    String q02 = q0(themeSettings);
                    if (q02 != null && (mwbVar = (mwb) hashMap.get(q02)) != null) {
                        lwbVar = (lwb) mwbVar.d0.get(tL_theme.id);
                    } else {
                        return;
                    }
                }
                if (lwbVar != null) {
                    TLRPC.TL_theme tL_theme2 = lwbVar.r;
                    if (tL_theme2 != null) {
                        mwbVar.d0.remove(tL_theme2.id);
                    }
                    lwbVar.r = tL_theme;
                    lwbVar.t = i10;
                    mwbVar.d0.put(tL_theme.id, lwbVar);
                    if (!mwb.a(lwbVar, themeSettings)) {
                        mwb.g(lwbVar, themeSettings);
                        mwb mwbVar2 = I;
                        if (mwbVar2 == mwbVar && mwbVar2.Z == lwbVar.a) {
                            t1(false, false);
                            mwb mwbVar3 = I;
                            if (J == mwbVar3) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            K1(mwbVar3, z12, -1, null);
                        }
                    }
                    TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                    if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.motion) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    lwbVar.q = z11;
                    mwbVar.U = false;
                } else {
                    return;
                }
            } else {
                if (mwbVar != null) {
                    str = mwbVar.k();
                    hashMap.remove(str);
                } else {
                    str = "remote" + tL_theme.id;
                    mwbVar = (mwb) hashMap.get(str);
                }
                if (mwbVar == null) {
                    return;
                }
                mwbVar.G = tL_theme;
                mwbVar.a = tL_theme.title;
                File file = new File(mwbVar.b);
                File file2 = new File(a.h(), bh4.o(str, ".attheme"));
                if (!file.equals(file2)) {
                    try {
                        bm.E(file, file2);
                        mwbVar.b = file2.getAbsolutePath();
                    } catch (Exception e10) {
                        mf4.g(e10, true);
                    }
                }
                if (z10) {
                    mwbVar.H = false;
                    mwbVar.h0 = null;
                    mwbVar.i0 = null;
                    dv7.f(mwbVar.F).a(mwbVar, dv7.a2);
                    dv7.f(mwbVar.F).a(mwbVar, dv7.b2);
                    hf4 H10 = hf4.H(mwbVar.F);
                    TLRPC.TL_theme tL_theme3 = mwbVar.G;
                    H10.Z(tL_theme3.document, tL_theme3, 1, 1);
                } else {
                    mwbVar.U = false;
                }
                hashMap.put(mwbVar.k(), mwbVar);
            }
            y1(true, false);
        }
    }

    public static void J(Context context, boolean z10) {
        float f10;
        float f11;
        TextPaint textPaint;
        float f12;
        Drawable[] drawableArr;
        O();
        if (!z10 && m3 == null) {
            Resources resources = context.getResources();
            h3 = resources.getDrawable(2131232831);
            l3 = resources.getDrawable(2131231755).mutate();
            m3 = new n97(0, false, false, null);
            n3 = new n97(0, false, true, null);
            o3 = new n97(0, true, false, null);
            p3 = new n97(0, true, true, null);
            q3 = new n97(1, false, false, null);
            r3 = new n97(1, false, true, null);
            s3 = new n97(1, true, false, null);
            t3 = new n97(1, true, true, null);
            k98 k98Var = new k98();
            x3 = k98Var;
            k98Var.a("M 34.141 16.042 C 37.384 17.921 40.886 20.001 44.211 21.965 C 46.139 23.104 49.285 24.729 49.586 25.917 C 50.289 28.687 48.484 30 46.274 30 L 6 30.021 C 3.79 30.021 2.075 30.023 2 26.021 L 2.009 3.417 C 2.009 0.417 5.326 -0.58 7.068 0.417 C 10.545 2.406 25.024 10.761 34.141 16.042 Z", 166.0f);
            x3.a("M 37.843 17.769 C 41.143 19.508 44.131 21.164 47.429 23.117 C 48.542 23.775 49.623 24.561 49.761 25.993 C 50.074 28.708 48.557 30 46.347 30 L 6 30.012 C 3.79 30.012 2 28.222 2 26.012 L 2.009 4.609 C 2.009 1.626 5.276 0.664 7.074 1.541 C 10.608 3.309 28.488 12.842 37.843 17.769 Z", 200.0f);
            x3.a("M 40.644 18.756 C 43.986 20.389 49.867 23.108 49.884 25.534 C 49.897 27.154 49.88 24.441 49.894 26.059 C 49.911 28.733 48.6 30 46.39 30 L 6 30.013 C 3.79 30.013 2 28.223 2 26.013 L 2.008 5.52 C 2.008 2.55 5.237 1.614 7.079 2.401 C 10.656 4 31.106 14.097 40.644 18.756 Z", 217.0f);
            x3.a("M 43.782 19.218 C 47.117 20.675 50.075 21.538 50.041 24.796 C 50.022 26.606 50.038 24.309 50.039 26.104 C 50.038 28.736 48.663 30 46.453 30 L 6 29.986 C 3.79 29.986 2 28.196 2 25.986 L 2.008 6.491 C 2.008 3.535 5.196 2.627 7.085 3.316 C 10.708 4.731 33.992 14.944 43.782 19.218 Z", 234.0f);
            x3.a("M 47.421 16.941 C 50.544 18.191 50.783 19.91 50.769 22.706 C 50.761 24.484 50.76 23.953 50.79 26.073 C 50.814 27.835 49.334 30 47.124 30 L 5 30.01 C 2.79 30.01 1 28.22 1 26.01 L 1.001 10.823 C 1.001 8.218 3.532 6.895 5.572 7.26 C 7.493 8.01 47.421 16.941 47.421 16.941 Z", 267.0f);
            x3.a("M 47.641 17.125 C 50.641 18.207 51.09 19.935 51.078 22.653 C 51.07 24.191 51.062 21.23 51.088 23.063 C 51.109 24.886 49.587 27 47.377 27 L 5 27.009 C 2.79 27.009 1 25.219 1 23.009 L 0.983 11.459 C 0.983 8.908 3.414 7.522 5.476 7.838 C 7.138 8.486 47.641 17.125 47.641 17.125 Z", 300.0f);
            x3.a("M 48 7 C 50.21 7 52 8.79 52 11 C 52 19 52 19 52 19 C 52 21.21 50.21 23 48 23 L 4 23 C 1.79 23 0 21.21 0 19 L 0 11 C 0 8.79 1.79 7 4 7 C 48 7 48 7 48 7 Z", 383.0f);
            y3 = resources.getDrawable(2131232101).mutate();
            z3 = resources.getDrawable(2131232101).mutate();
            A3 = resources.getDrawable(2131232101).mutate();
            B3 = resources.getDrawable(2131232101).mutate();
            F3 = resources.getDrawable(2131232101).mutate();
            H3 = resources.getDrawable(2131232101).mutate();
            C3 = resources.getDrawable(2131232187).mutate();
            D3 = resources.getDrawable(2131232187).mutate();
            G3 = resources.getDrawable(2131232188).mutate();
            I3 = resources.getDrawable(2131232188).mutate();
            E3 = new go7();
            L3 = resources.getDrawable(2131231316).mutate();
            M3 = resources.getDrawable(2131232434).mutate();
            N3 = resources.getDrawable(2131232434).mutate();
            O3 = resources.getDrawable(2131232434).mutate();
            P3 = resources.getDrawable(2131232434).mutate();
            Q3 = resources.getDrawable(2131232342).mutate();
            R3 = resources.getDrawable(2131232342).mutate();
            S3 = resources.getDrawable(2131232342).mutate();
            T3 = resources.getDrawable(2131232342).mutate();
            U3 = resources.getDrawable(2131232306).mutate();
            V3 = resources.getDrawable(2131232306).mutate();
            W3 = resources.getDrawable(2131232306).mutate();
            X3 = resources.getDrawable(2131232306).mutate();
            Z3 = resources.getDrawable(2131232306).mutate();
            Y3 = resources.getDrawable(2131232306).mutate();
            a4 = resources.getDrawable(2131232434).mutate();
            b4 = resources.getDrawable(2131232342).mutate();
            J3 = resources.getDrawable(2131232434).mutate();
            K3 = resources.getDrawable(2131232342).mutate();
            c4 = resources.getDrawable(2131232051).mutate();
            d4 = resources.getDrawable(2131232051).mutate();
            e4 = resources.getDrawable(2131232051).mutate();
            f4 = resources.getDrawable(2131232051).mutate();
            g4 = resources.getDrawable(2131232829);
            h4 = resources.getDrawable(2131232200).mutate();
            i4 = resources.getDrawable(2131232200).mutate();
            j4 = resources.getDrawable(2131232446);
            k4 = resources.getDrawable(2131231632).mutate();
            l4 = resources.getDrawable(2131231316);
            Drawable mutate = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr2 = G4;
            drawableArr2[0] = mutate;
            Drawable mutate2 = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr3 = H4;
            drawableArr3[0] = mutate2;
            Drawable mutate3 = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr4 = I4;
            drawableArr4[0] = mutate3;
            Drawable mutate4 = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr5 = J4;
            drawableArr5[0] = mutate4;
            drawableArr2[1] = resources.getDrawable(2131230996).mutate();
            drawableArr3[1] = resources.getDrawable(2131230996).mutate();
            drawableArr4[1] = resources.getDrawable(2131230996).mutate();
            drawableArr5[1] = resources.getDrawable(2131230996).mutate();
            O4 = resources.getDrawable(2131230995).mutate();
            P4 = resources.getDrawable(2131230994).mutate();
            Q4 = resources.getDrawable(2131230994).mutate();
            int i10 = 0;
            while (true) {
                drawableArr = M4;
                if (i10 >= 2) {
                    break;
                }
                K4[i10] = resources.getDrawable(2131232588).mutate();
                L4[i10] = resources.getDrawable(2131232589).mutate();
                drawableArr[i10] = resources.getDrawable(2131232132).mutate();
                N4[i10] = resources.getDrawable(2131232327).mutate();
                i10++;
            }
            V4 = resources.getDrawable(2131231943).mutate();
            W4 = resources.getDrawable(2131231943).mutate();
            X4 = resources.getDrawable(2131231941).mutate();
            Y4 = resources.getDrawable(2131231941).mutate();
            m4 = resources.getDrawable(2131230896);
            n4 = resources.getDrawable(2131230901);
            o4 = resources.getDrawable(2131230900);
            v4 = resources.getDrawable(2131230899);
            x4 = resources.getDrawable(2131230898);
            w4 = resources.getDrawable(2131230895);
            y4 = resources.getDrawable(2131230902);
            z4 = resources.getDrawable(2131230897);
            A4 = resources.getDrawable(2131232539);
            B4 = resources.getDrawable(2131232263);
            C4 = resources.getDrawable(2131232264);
            D4 = resources.getDrawable(2131232069);
            E4 = resources.getDrawable(2131231232);
            F4 = resources.getDrawable(2131231233);
            p4 = resources.getDrawable(2131231243).mutate();
            R4 = resources.getDrawable(2131232477);
            q4 = resources.getDrawable(2131231093).mutate();
            r4 = resources.getDrawable(2131231092);
            s4 = resources.getDrawable(2131232444).mutate();
            t4 = resources.getDrawable(2131231757).mutate();
            u4 = resources.getDrawable(2131231138);
            int M10 = bm.M(2.0f);
            RectF rectF = new RectF();
            Z4[0] = new Path();
            Z4[0].moveTo(bm.M(7.0f), bm.M(3.0f));
            Z4[0].lineTo(bm.M(14.0f), bm.M(3.0f));
            f10 = 14.0f;
            Z4[0].lineTo(bm.M(21.0f), bm.M(10.0f));
            Z4[0].lineTo(bm.M(21.0f), bm.M(20.0f));
            int i11 = M10 << 1;
            f11 = 3.0f;
            rectF.set(bm.M(21.0f) - i11, bm.M(19.0f) - M10, bm.M(21.0f), bm.M(19.0f) + M10);
            Z4[0].arcTo(rectF, 0.0f, 90.0f, false);
            Z4[0].lineTo(bm.M(6.0f), bm.M(21.0f));
            rectF.set(bm.M(5.0f), bm.M(19.0f) - M10, bm.M(5.0f) + i11, bm.M(19.0f) + M10);
            Z4[0].arcTo(rectF, 90.0f, 90.0f, false);
            Z4[0].lineTo(bm.M(5.0f), bm.M(4.0f));
            rectF.set(bm.M(5.0f), bm.M(3.0f), bm.M(5.0f) + i11, bm.M(3.0f) + i11);
            Z4[0].arcTo(rectF, 180.0f, 90.0f, false);
            Z4[0].close();
            Z4[1] = new Path();
            Z4[1].moveTo(bm.M(14.0f), bm.M(5.0f));
            Z4[1].lineTo(bm.M(19.0f), bm.M(10.0f));
            Z4[1].lineTo(bm.M(14.0f), bm.M(10.0f));
            Z4[1].close();
            b5 = resources.getDrawable(2131231113).mutate();
            c5 = resources.getDrawable(2131232355).mutate();
            Drawable[][] drawableArr6 = U4;
            drawableArr6[0][0] = M(bm.M(44.0f), 2131232358);
            drawableArr6[0][1] = M(bm.M(44.0f), 2131232358);
            drawableArr6[1][0] = M(bm.M(44.0f), 2131232357);
            drawableArr6[1][1] = M(bm.M(44.0f), 2131232357);
            drawableArr6[2][0] = M(bm.M(44.0f), 2131232356);
            drawableArr6[2][1] = M(bm.M(44.0f), 2131232356);
            drawableArr6[3][0] = M(bm.M(44.0f), 2131232354);
            drawableArr6[3][1] = M(bm.M(44.0f), 2131232354);
            drawableArr6[4][0] = M(bm.M(44.0f), 2131232353);
            drawableArr6[4][1] = M(bm.M(44.0f), 2131232353);
            zo2 M11 = M(bm.M(44.0f), 2131232108);
            Drawable[] drawableArr7 = T4;
            drawableArr7[0] = M11;
            drawableArr7[1] = M(bm.M(44.0f), 2131232108);
            Drawable mutate5 = resources.getDrawable(2131232219).mutate();
            Drawable[] drawableArr8 = S4;
            drawableArr8[0] = mutate5;
            drawableArr8[1] = resources.getDrawable(2131232219).mutate();
            i3 = k10.e(context, 2131231035);
            j3 = k10.e(context, 2131232755);
            jx9 jx9Var = new jx9((byte) 0);
            Paint paint = new Paint(1);
            jx9Var.b = paint;
            paint.setShadowLayer(bm.M(4.0f), 0.0f, 0.0f, 1593835520);
            k3 = jx9Var;
            bm.clear();
            cm.clear();
            Drawable drawable = x4;
            int i12 = bd;
            c("drawableBotInline", drawable, i12);
            c("drawableBotWebView", y4, i12);
            c("drawableBotLock", A4, i12);
            c("drawableBotLink", v4, i12);
            c("drawable_botInvite", z4, i12);
            c("drawableGoIcon", u4, i12);
            c("drawableCommentSticker", C4, i12);
            c("drawableMsgError", j4, xd);
            c("drawableMsgIn", m3, -1);
            c("drawableMsgInSelected", n3, -1);
            c("drawableMsgInMedia", q3, -1);
            c("drawableMsgInMediaSelected", r3, -1);
            c("drawableMsgInInstant", h4, ud);
            c("drawableMsgOut", o3, -1);
            c("drawableMsgOutSelected", p3, -1);
            c("drawableMsgOutMedia", s3, -1);
            c("drawableMsgOutMediaSelected", t3, -1);
            Drawable drawable2 = drawableArr4[0];
            int i13 = Mb;
            c("drawableMsgOutCallAudio", drawable2, i13);
            Drawable drawable3 = drawableArr5[0];
            int i14 = Nb;
            c("drawableMsgOutCallAudioSelected", drawable3, i14);
            c("drawableMsgOutCallVideo", drawableArr4[1], i13);
            c("drawableMsgOutCallVideo", drawableArr5[1], i14);
            c("drawableMsgOutCheck", y3, Ab);
            c("drawableMsgOutCheckSelected", z3, Bb);
            Drawable drawable4 = A3;
            int i15 = Cb;
            c("drawableMsgOutCheckRead", drawable4, i15);
            Drawable drawable5 = B3;
            int i16 = Db;
            c("drawableMsgOutCheckReadSelected", drawable5, i16);
            c("drawableMsgOutHalfCheck", C3, i15);
            c("drawableMsgOutHalfCheckSelected", D3, i16);
            c("drawableMsgOutInstant", i4, i13);
            c("drawableMsgOutMenu", e4, Kb);
            c("drawableMsgOutMenuSelected", f4, Lb);
            Drawable drawable6 = W3;
            int i17 = Ib;
            c("drawableMsgOutPinned", drawable6, i17);
            Drawable drawable7 = X3;
            int i18 = Jb;
            c("drawableMsgOutPinnedSelected", drawable7, i18);
            c("drawableMsgOutReplies", S3, i17);
            c("drawableMsgOutReplies", T3, i18);
            c("drawableMsgOutViews", O3, i17);
            c("drawableMsgOutViewsSelected", P3, i18);
            Drawable drawable8 = H3;
            int i19 = Zc;
            c("drawableMsgStickerCheck", drawable8, i19);
            c("drawableMsgStickerHalfCheck", I3, i19);
            c("drawableMsgStickerPinned", Y3, i19);
            c("drawableMsgStickerReplies", K3, i19);
            c("drawableMsgStickerViews", J3, i19);
            c("drawableReplyIcon", r4, i12);
            c("drawableCloseIcon", s4, i12);
            c("drawableMoreIcon", t4, i12);
            c("drawableShareIcon", q4, i12);
            c("drawableMuteIcon", k4, fd);
            c("drawableLockIcon", l4, gd);
            c("drawable_chat_pollHintDrawableOut", drawableArr[1], Ob);
            c("drawable_chat_pollHintDrawableIn", drawableArr[0], Bd);
            j(z10, false);
        } else {
            f10 = 14.0f;
            f11 = 3.0f;
        }
        if (!z10 && (textPaint = C2) != null) {
            textPaint.setTextSize(bm.M(12.0f));
            D2.setTextSize(bm.M(12.0f));
            E2.setTextSize(bm.M(11.0f));
            G2.setTextSize(bm.M(15.0f));
            H2.setTextSize(bm.M(15.0f));
            I2.setTextSize(bm.M(13.0f));
            N2.setTextSize(bm.M(12.0f));
            F2.setTextSize(bm.M(12.0f));
            O2.setTextSize(bm.M(16.0f));
            P2.setTextSize(bm.M(15.0f));
            Q2.setTextSize(bm.M(15.0f));
            R2.setTextSize(bm.M(15.0f));
            S2.setTextSize(bm.M(13.0f));
            J2.setTextSize(bm.M(12.0f));
            W2.setTextSize(bm.M(f12));
            Y2.setTextSize(bm.M(f12));
            Z2.setTextSize(bm.M(f12));
            float f13 = (((bna.R0 << 1) + 10) / f11) - 1.0f;
            d3.setTextSize(bm.M(f13));
            X2.setTextSize(bm.M(f12));
            U2.setTextSize(bm.M(f13));
            V2.setTextSize(bm.M(12.0f));
            T2.setTextSize(bm.M(12.0f));
            K2.setTextSize(bm.M(13.0f));
            L2.setTextSize(bm.M(13.0f));
            M2.setTextSize(bm.M(13.0f));
            X1.setStrokeWidth(bm.M(1.0f));
            Z1.setStrokeWidth(bm.M(1.1f));
            s2.setTextSize(bm.M(Math.max(16, bna.R0) - 2));
            t2.setTextSize(bm.M(Math.max(16, bna.R0) - 2));
            u2.setTextSize(bm.M(Math.max(16, bna.R0) - 3));
            v2.setTextSize(bm.M(Math.max(16, bna.R0)));
            f3.setTextSize(bm.M(15.0f));
            g3.setTextSize(bm.M(13.0f));
            k2.setStrokeWidth(bm.M(f11));
            l2.setStrokeWidth(bm.M(2.33f));
            e3.setTextSize(bm.M(f10));
            e3.setTypeface(bm.o());
        }
    }

    public static String J0() {
        hwb hwbVar = I.j0;
        if (hwbVar != null) {
            return hwbVar.c;
        }
        if (g1()) {
            return "t";
        }
        return "d";
    }

    public static void J1(mwb mwbVar) {
        Collections.sort(mwbVar.c0, new hma((byte) 9));
    }

    public static ShapeDrawable K(int i10, int i11) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static pg0 K0(int i10, int i11, iwb iwbVar) {
        if (i11 >= 0) {
            return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), new ColorDrawable(w0(i11, iwbVar)), new ColorDrawable(-1));
        }
        return f0(i10, 2, -1);
    }

    public static void K1(mwb mwbVar, boolean z10, int i10, View view) {
        int[] iArr = new int[2];
        if (view != null && view.isAttachedToWindow()) {
            view.getLocationInWindow(iArr);
            iArr[0] = (view.getMeasuredWidth() / 2) + iArr[0];
            iArr[1] = (view.getMeasuredHeight() / 2) + iArr[1];
        } else {
            iArr[0] = bm.q.x / 2;
            iArr[1] = 0;
        }
        dv7.e().k(dv7.y4, mwbVar, Boolean.valueOf(z10), iArr, Integer.valueOf(i10), Boolean.TRUE, null);
    }

    public static ShapeDrawable L(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f10, i11, i12, Shader.TileMode.CLAMP));
        return shapeDrawable;
    }

    public static pg0 L0(iwb iwbVar, boolean z10) {
        int w02 = w0(i6, iwbVar);
        if (z10) {
            return K0(w02, d6, iwbVar);
        }
        return f0(w02, 2, -1);
    }

    public static int L1(SparseIntArray sparseIntArray) {
        int i10 = vb;
        int i11 = wb;
        int i12 = rb;
        int[] iArr = {i12, ub, i10, i11};
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            int i18 = iArr[i17];
            if (i18 == i12 || sparseIntArray.indexOfKey(i18) >= 0) {
                int i19 = sparseIntArray.get(i18, fm[i18]);
                int red = Color.red(i19) + i13;
                int green = Color.green(i19) + i15;
                i14++;
                i16 = Color.blue(i19) + i16;
                i15 = green;
                i13 = red;
            }
        }
        return Color.rgb(i13 / i14, i15 / i14, i16 / i14);
    }

    public static zo2 M(int i10, int i11) {
        Drawable drawable;
        if (i11 != 0) {
            drawable = k10.e(a.b, i11);
        } else {
            drawable = null;
        }
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(-1);
        zo2 zo2Var = new zo2(shapeDrawable, drawable);
        zo2Var.h = i10;
        zo2Var.n = i10;
        return zo2Var;
    }

    public static pg0 M0(boolean z10) {
        int x02 = x0(null, i6, false);
        if (z10) {
            return K0(x02, d6, null);
        }
        return f0(x02, 2, -1);
    }

    public static void M1(e eVar) {
        String M02;
        if (o != 0) {
            if (eVar != null) {
                try {
                    m41 b02 = m41.b0(eVar);
                    if (o == 3) {
                        M02 = kh6.M0(2131753770, "AutoNightSystemModeOff");
                    } else {
                        M02 = kh6.M0(2131753775, "AutoNightModeOff");
                    }
                    b02.J(2131623938, M02, kh6.M0(2131745159, "Settings"), 5000, false, new m09(eVar, (byte) 7)).j();
                } catch (Exception e10) {
                    mf4.g(e10, true);
                }
            }
            o = 0;
            w1();
            A();
        }
    }

    public static pg0 N(int i10, int i11, int i12) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new yvb(i11, i12));
    }

    public static Drawable N0(int i10, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 29 && (drawable instanceof StateListDrawable)) {
            return ((StateListDrawable) drawable).getStateDrawable(i10);
        }
        if (tm == null) {
            try {
                tm = StateListDrawable.class.getDeclaredMethod("getStateDrawable", Integer.TYPE);
            } catch (Throwable unused) {
            }
        }
        Method method = tm;
        if (method != null) {
            try {
                return (Drawable) method.invoke(drawable, Integer.valueOf(i10));
            } catch (Exception unused2) {
                return null;
            }
        }
        return null;
    }

    public static void N1(pa7 pa7Var) {
        w50 w50Var = d5;
        if (w50Var == null) {
            return;
        }
        if (w50Var.i != null && pa7Var != null) {
            HashMap hashMap = e5;
            if (hashMap == null) {
                hashMap = new HashMap();
                e5 = hashMap;
            }
            hashMap.put(pa7Var, d5);
            d5.d(false, null);
            bm.g3(new mu1(pa7Var, (byte) 3), 200L);
            d5 = null;
            return;
        }
        w50Var.i = null;
    }

    public static void O() {
        P();
        if (C2 == null) {
            C2 = new TextPaint(1);
            TextPaint textPaint = new TextPaint(1);
            D2 = textPaint;
            TextPaint i10 = op9.i(textPaint, 1);
            E2 = i10;
            TextPaint i11 = op9.i(i10, 1);
            G2 = i11;
            i11.setTypeface(bm.o());
            S1 = new Paint(1);
            Paint paint = new Paint(1);
            T1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = T1;
            Paint.Cap cap = Paint.Cap.ROUND;
            paint2.setStrokeCap(cap);
            TextPaint textPaint2 = new TextPaint(1);
            H2 = textPaint2;
            I2 = op9.i(textPaint2, 1);
            Paint paint3 = new Paint();
            U1 = paint3;
            paint3.setPathEffect(yb6.c());
            Paint paint4 = new Paint();
            V1 = paint4;
            paint4.setPathEffect(yb6.c());
            Paint paint5 = new Paint();
            W1 = paint5;
            paint5.setPathEffect(yb6.c());
            Paint paint6 = new Paint(1);
            k2 = paint6;
            paint6.setStrokeCap(cap);
            k2.setStyle(style);
            k2.setColor(-1610612737);
            Paint paint7 = new Paint(1);
            l2 = paint7;
            paint7.setStrokeCap(cap);
            l2.setStyle(style);
            N2 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            F2 = textPaint3;
            textPaint3.setTypeface(Typeface.DEFAULT_BOLD);
            TextPaint textPaint4 = new TextPaint(1);
            O2 = textPaint4;
            P2 = op9.i(textPaint4, 1);
            TextPaint textPaint5 = new TextPaint(1);
            Q2 = textPaint5;
            TextPaint i12 = op9.i(textPaint5, 1);
            R2 = i12;
            S2 = op9.i(i12, 1);
            J2 = new TextPaint(1);
            TextPaint textPaint6 = new TextPaint(1);
            K2 = textPaint6;
            L2 = op9.i(textPaint6, 1);
            T2 = new TextPaint(1);
            U2 = new TextPaint(1);
            V2 = new TextPaint(1);
            TextPaint textPaint7 = new TextPaint(1);
            W2 = textPaint7;
            X2 = op9.i(textPaint7, 1);
            TextPaint textPaint8 = new TextPaint(1);
            Y2 = textPaint8;
            Z2 = op9.i(textPaint8, 1);
            TextPaint textPaint9 = new TextPaint(1);
            d3 = textPaint9;
            c3 = op9.i(textPaint9, 1);
            e3 = new TextPaint(1);
            TextPaint textPaint10 = new TextPaint(1);
            M2 = textPaint10;
            textPaint10.setTypeface(bm.o());
            Paint paint8 = new Paint(1);
            X1 = paint8;
            paint8.setStyle(style);
            X1.setStrokeCap(cap);
            Y1 = new Paint(1);
            Paint paint9 = new Paint(1);
            Z1 = paint9;
            paint9.setStyle(style);
            Z1.setStrokeCap(cap);
            a2 = new Paint(1);
            b2 = new Paint(1);
            c2 = new Paint(1);
            Paint paint10 = new Paint(1);
            d2 = paint10;
            paint10.setStyle(style);
            d2.setStrokeCap(cap);
            s2 = new TextPaint(1);
            t2 = new TextPaint(1);
            u2 = new TextPaint(1);
            TextPaint i13 = op9.i(s2, 1);
            v2 = i13;
            i13.setTypeface(bm.o());
            Paint paint11 = new Paint(1);
            h2 = paint11;
            paint11.setColor(352321536);
            i2 = new Paint(1);
            TextPaint textPaint11 = new TextPaint(1);
            f3 = textPaint11;
            g3 = op9.i(textPaint11, 1);
            j2 = new Paint();
            new Paint(1);
            m2 = new Paint(1);
            n2 = new Paint(1);
            e2 = new Paint(1);
            f2 = new Paint(7);
            g2 = new Paint(7);
            d(yd, e2, "paintChatMessageBackgroundSelected");
            Paint paint12 = f2;
            int i14 = cd;
            d(i14, paint12, "paintChatActionBackground");
            d(i14, h2, "paintChatActionBackgroundDarken");
            d(dd, g2, "paintChatActionBackgroundSelected");
            TextPaint textPaint12 = s2;
            int i15 = Zc;
            d(i15, textPaint12, "paintChatActionText");
            d(i15, t2, "paintChatActionText2");
            d(i15, u2, "paintChatActionText3");
            d(Ed, Q2, "paintChatBotButton");
            d(Je, j2, "paintChatComposeBackground");
            d(nd, i2, "paintChatTimeBackground");
        }
    }

    public static float[] O0(int i10) {
        ThreadLocal threadLocal;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        threadLocal = qm;
                    } else {
                        threadLocal = pm;
                    }
                } else {
                    threadLocal = om;
                }
            } else {
                threadLocal = nm;
            }
        } else {
            threadLocal = mm;
        }
        float[] fArr = (float[]) threadLocal.get();
        if (fArr == null) {
            float[] fArr2 = new float[3];
            threadLocal.set(fArr2);
            return fArr2;
        }
        return fArr;
    }

    public static boolean O1(int i10, int i11) {
        float red = Color.red(i10) / 255.0f;
        float green = Color.green(i10) / 255.0f;
        float blue = Color.blue(i10) / 255.0f;
        float red2 = ((Color.red(i11) / 255.0f) * 0.5f) + (red * 0.5f);
        float green2 = (((Color.green(i11) / 255.0f) * 0.5f) + (green * 0.5f)) * 0.7152f;
        float blue2 = (((Color.blue(i11) / 255.0f) * 0.5f) + (blue * 0.5f)) * 0.0722f;
        float f10 = blue * 0.0722f;
        float f11 = f10 + (green * 0.7152f) + (red * 0.2126f);
        if (blue2 + green2 + (red2 * 0.2126f) <= 0.705f && f11 <= 0.705f) {
            return false;
        }
        return true;
    }

    public static void P() {
        synchronized (c) {
            if (o2 == null) {
                o2 = new TextPaint(1);
                x2 = new TextPaint(1);
                y2 = new TextPaint[6];
                z2 = new TextPaint(1);
                A2 = new TextPaint(1);
                B2 = new TextPaint(1);
                TextPaint textPaint = new TextPaint(1);
                w2 = textPaint;
                textPaint.setTypeface(bm.o());
                TextPaint textPaint2 = new TextPaint(1);
                W2 = textPaint2;
                textPaint2.setTypeface(bm.o());
                TextPaint textPaint3 = new TextPaint(1);
                Y2 = textPaint3;
                textPaint3.setTypeface(bm.o());
                Z2 = new TextPaint(1);
                a3 = new TextPaint(1);
                b3 = new TextPaint(1);
                c3 = new TextPaint(1);
                TextPaint textPaint4 = new TextPaint(1);
                d3 = textPaint4;
                textPaint4.setTypeface(bm.o());
                X2 = new TextPaint(1);
                U2 = new TextPaint(1);
                T2 = new TextPaint(1);
                TextPaint textPaint5 = new TextPaint(1);
                p2 = textPaint5;
                Typeface typeface = Typeface.MONOSPACE;
                textPaint5.setTypeface(typeface);
                TextPaint textPaint6 = new TextPaint(1);
                q2 = textPaint6;
                textPaint6.setTypeface(typeface);
                TextPaint textPaint7 = new TextPaint(1);
                r2 = textPaint7;
                textPaint7.setTypeface(typeface);
                new TextPaint(1);
                V2 = new TextPaint(1);
            }
            float[] fArr = {0.68f, 0.46f, 0.34f, 0.28f, 0.22f, 0.19f};
            int i10 = 0;
            while (true) {
                TextPaint[] textPaintArr = y2;
                if (i10 < textPaintArr.length) {
                    textPaintArr[i10] = new TextPaint(1);
                    y2[i10].setTextSize(bm.M(fArr[i10] * 120.0f));
                    i10++;
                } else {
                    z2.setTextSize(bm.M(46.0f));
                    A2.setTextSize(bm.M(38.0f));
                    B2.setTextSize(bm.M(30.0f));
                    o2.setTextSize(bm.M(bna.R0));
                    x2.setTextSize(bm.M(14.0f));
                    w2.setTextSize(bm.M(15.0f));
                    float f10 = ((bna.R0 << 1) + 10) / 3.0f;
                    W2.setTextSize(bm.M(f10));
                    Y2.setTextSize(bm.M(f10));
                    Z2.setTextSize(bm.M(f10));
                    float f11 = f10 - 1.0f;
                    a3.setTextSize(bm.M(f11));
                    b3.setTextSize(bm.M(f10));
                    V2.setTextSize(bm.M(12.0f));
                    d3.setTextSize(bm.M(f11));
                    c3.setTextSize(bm.M(f10 - 2.0f));
                    X2.setTextSize(bm.M(f10));
                    U2.setTextSize(bm.M(f11));
                    p2.setTextSize(bm.M(Math.max(Math.min(10, bna.R0 - 1), bna.R0 - 2)));
                    q2.setTextSize(bm.M(Math.max(Math.min(10, bna.R0 - 2), bna.R0 - 3)));
                    r2.setTextSize(bm.M(Math.max(Math.min(10, bna.R0 - 2), bna.R0 - 5)));
                }
            }
        }
    }

    public static mwb P0(String str) {
        return (mwb) H.get(str);
    }

    public static void Q(Context context) {
        if (j0 == null) {
            Paint paint = new Paint();
            j0 = paint;
            paint.setStrokeWidth(1.0f);
            Paint paint2 = new Paint();
            k0 = paint2;
            paint2.setStrokeWidth(1.0f);
            p0 = new Paint(1);
            Paint paint3 = new Paint(1);
            n0 = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            n0.setStrokeWidth(bm.M(2.0f));
            n0.setStrokeCap(Paint.Cap.ROUND);
            Paint paint4 = new Paint(1);
            m0 = paint4;
            paint4.setColor(0);
            m0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            o0 = new Paint(1);
            Paint paint5 = new Paint();
            l0 = paint5;
            paint5.setPathEffect(yb6.c());
            Resources resources = context.getResources();
            Drawable drawable = resources.getDrawable(2131231005);
            Drawable[] drawableArr = q0;
            drawableArr[0] = drawable;
            drawableArr[1] = resources.getDrawable(2131231220);
            drawableArr[2] = resources.getDrawable(2131232172);
            drawableArr[3] = resources.getDrawable(2131232174);
            drawableArr[4] = resources.getDrawable(2131232170);
            drawableArr[5] = resources.getDrawable(2131232169);
            drawableArr[6] = resources.getDrawable(2131232168);
            drawableArr[7] = resources.getDrawable(2131232171);
            drawableArr[8] = resources.getDrawable(2131232173);
            drawableArr[9] = resources.getDrawable(2131232167);
            drawableArr[10] = resources.getDrawable(2131232172);
            drawableArr[11] = resources.getDrawable(2131231004);
            drawableArr[12] = resources.getDrawable(2131232498);
            drawableArr[13] = resources.getDrawable(2131232396);
            drawableArr[14] = resources.getDrawable(2131231121);
            drawableArr[15] = resources.getDrawable(2131231186);
            drawableArr[16] = resources.getDrawable(2131231184);
            drawableArr[17] = resources.getDrawable(2131231622);
            drawableArr[18] = resources.getDrawable(2131231615);
            drawableArr[19] = resources.getDrawable(2131231620);
            drawableArr[20] = resources.getDrawable(2131231115);
            drawableArr[21] = resources.getDrawable(2131231114);
            drawableArr[22] = resources.getDrawable(2131231128);
            drawableArr[23] = resources.getDrawable(2131231129);
            drawableArr[24] = resources.getDrawable(2131231181);
            ia9 ia9Var = u1;
            if (ia9Var != null) {
                ia9Var.setCallback(null);
                u1.y(false);
            }
            ia9 ia9Var2 = v1;
            if (ia9Var2 != null) {
                ia9Var2.y(false);
            }
            ia9 ia9Var3 = w1;
            if (ia9Var3 != null) {
                ia9Var3.y(false);
            }
            ia9 ia9Var4 = x1;
            if (ia9Var4 != null) {
                ia9Var4.y(false);
            }
            ia9 ia9Var5 = y1;
            if (ia9Var5 != null) {
                ia9Var5.y(false);
            }
            ia9 ia9Var6 = z1;
            if (ia9Var6 != null) {
                ia9Var6.y(false);
            }
            u1 = new ia9(2131623979, bm.M(36.0f), bm.M(36.0f), false, null);
            v1 = new ia9(2131623978, bm.M(36.0f), bm.M(36.0f), false, null);
            w1 = new ia9(2131623984, bm.M(36.0f), bm.M(36.0f), false, null);
            x1 = new ia9(2131623981, bm.M(36.0f), bm.M(36.0f), false, null);
            y1 = new ia9(2131623985, bm.M(36.0f), bm.M(36.0f), false, null);
            z1 = new ia9(2131623974, bm.M(30.0f), bm.M(30.0f), false, null);
            H1 = new ia9(2131624243, bm.M(36.0f), bm.M(36.0f), false, null);
            I1 = new ia9(2131624246, bm.M(36.0f), bm.M(36.0f), false, null);
            L1 = new ia9(2131624245, bm.M(36.0f), bm.M(36.0f), false, null);
            M1 = new ia9(2131624248, bm.M(36.0f), bm.M(36.0f), false, null);
            J1 = new ia9(2131624241, bm.M(36.0f), bm.M(36.0f), false, null);
            O1 = new ia9(2131624247, bm.M(36.0f), bm.M(36.0f), false, null);
            N1 = new ia9(2131624244, bm.M(36.0f), bm.M(36.0f), false, null);
            K1 = new ia9(2131624240, bm.M(28.0f), bm.M(28.0f), false, null);
            k();
        }
    }

    public static Drawable Q0(String str) {
        return (Drawable) bm.get(str);
    }

    public static kn7 R(int i10, int i11) {
        int i12;
        int i13;
        kn7 kn7Var = new kn7(false, -2368069, -9722489, -2762611, -7817084);
        Bitmap bitmap = null;
        if (i10 > 0 && i11 > 0) {
            i13 = i10;
            i12 = i11;
        } else {
            Point point = bm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            e4d c10 = s4d.c();
            if (c10 != null) {
                bitmap = c10.a;
            }
            i12 = max;
            i13 = min;
        }
        if (bitmap == null) {
            bitmap = uob.c(1.0f, 2131623998, i13, i12, -16777216, 2);
        }
        kn7Var.u(34, bitmap);
        kn7Var.v(kn7Var.e());
        return kn7Var;
    }

    public static Drawable R0(String str, iwb iwbVar) {
        Drawable drawable;
        if (iwbVar != null) {
            drawable = iwbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return (Drawable) bm.get(str);
    }

    public static void S(Context context) {
        Q(context);
        if (K0 == null) {
            TextPaint textPaint = new TextPaint(1);
            K0 = textPaint;
            TextPaint i10 = op9.i(textPaint, 1);
            L0 = i10;
            i10.setTypeface(bm.o());
            v0 = new Paint(1);
            s0 = new Paint(1);
            z0 = new Paint(1);
        }
        K0.setTextSize(bm.M(12.0f));
        L0.setTextSize(bm.M(13.0f));
        if (A0 == null) {
            Resources resources = context.getResources();
            A0 = new TextPaint[2];
            B0 = new TextPaint[2];
            E0 = new TextPaint[2];
            G0 = new TextPaint[2];
            for (int i11 = 0; i11 < 2; i11++) {
                A0[i11] = new TextPaint(1);
                A0[i11].setTypeface(bm.o());
                B0[i11] = new TextPaint(1);
                B0[i11].setTypeface(bm.o());
                E0[i11] = new TextPaint(1);
                G0[i11] = new TextPaint(1);
            }
            TextPaint textPaint2 = new TextPaint(1);
            C0 = textPaint2;
            TextPaint i12 = op9.i(textPaint2, 1);
            D0 = i12;
            TextPaint i13 = op9.i(i12, 1);
            F0 = i13;
            H0 = op9.i(i13, 1);
            I0 = new TextPaint(1);
            J0 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            M0 = textPaint3;
            TextPaint i14 = op9.i(textPaint3, 1);
            N0 = i14;
            O0 = op9.i(i14, 1);
            P0 = new TextPaint(1);
            TextPaint textPaint4 = new TextPaint(1);
            Q0 = textPaint4;
            textPaint4.setTypeface(bm.o());
            t0 = new Paint();
            u0 = new Paint(1);
            x0 = new Paint(1);
            w0 = new Paint(1);
            y0 = new Paint(1);
            Z0 = resources.getDrawable(2131231635);
            a1 = resources.getDrawable(2131232252);
            S0 = resources.getDrawable(2131231629).mutate();
            R0 = resources.getDrawable(2131231033).mutate();
            T0 = resources.getDrawable(2131231993).mutate();
            U0 = resources.getDrawable(2131231629).mutate();
            V0 = resources.getDrawable(2131231631);
            W0 = new go7();
            X0 = resources.getDrawable(2131231638);
            Y0 = resources.getDrawable(2131231634).mutate();
            b1 = resources.getDrawable(2131231632).mutate();
            c1 = resources.getDrawable(2131231637).mutate();
            d1 = resources.getDrawable(2131231951).mutate();
            e1 = resources.getDrawable(2131232826).mutate();
            f1 = new v1a(0);
            g1 = new v1a(1);
            h1 = new v1a(2);
            i1 = resources.getDrawable(2131232827).mutate();
            m1 = resources.getDrawable(2131231103).mutate();
            n1 = resources.getDrawable(2131231105).mutate();
            o1 = resources.getDrawable(2131231104).mutate();
            p1 = resources.getDrawable(2131231103).mutate();
            q1 = resources.getDrawable(2131231105).mutate();
            r1 = resources.getDrawable(2131231104).mutate();
            j1 = resources.getDrawable(2131231633);
            k1 = resources.getDrawable(2131232306).mutate();
            l1 = resources.getDrawable(2131232306).mutate();
            t1 = resources.getDrawable(2131232251);
            r0 = resources.getDrawable(2131232600);
            RectF rectF = new RectF();
            a5[0] = new Path();
            a5[2] = new Path();
            float M10 = bm.M(12.0f);
            float M11 = bm.M(12.0f);
            rectF.set(M10 - bm.M(5.0f), M11 - bm.M(5.0f), bm.M(5.0f) + M10, bm.M(5.0f) + M11);
            a5[2].arcTo(rectF, -160.0f, -110.0f, true);
            a5[2].arcTo(rectF, 20.0f, -110.0f, true);
            a5[0].moveTo(M10, bm.M(8.0f) + M11);
            a5[0].lineTo(M10, bm.M(2.0f) + M11);
            a5[0].lineTo(bm.M(3.0f) + M10, bm.M(5.0f) + M11);
            a5[0].close();
            a5[0].moveTo(M10, M11 - bm.M(8.0f));
            a5[0].lineTo(M10, M11 - bm.M(2.0f));
            a5[0].lineTo(M10 - bm.M(3.0f), M11 - bm.M(5.0f));
            a5[0].close();
            n();
        }
        F0.setTextSize(bm.M(14.0f));
        H0.setTextSize(bm.M(12.0f));
        I0.setTextSize(bm.M(12.0f));
        I0.setTypeface(bm.o());
        J0.setTextSize(bm.M(12.0f));
        J0.setTypeface(bm.o());
        M0.setTextSize(bm.M(13.0f));
        N0.setTextSize(bm.M(11.0f));
        O0.setTextSize(bm.M(15.0f));
        P0.setTextSize(bm.M(15.0f));
        Q0.setTextSize(bm.M(10.0f));
        C0.setTextSize(bm.M(16.0f));
        D0.setTextSize(bm.M(16.0f));
    }

    public static SparseIntArray S0(File file, String str, String[] strArr) {
        boolean z10;
        File file2;
        FileInputStream fileInputStream;
        int intValue;
        SparseIntArray sparseIntArray = new SparseIntArray();
        FileInputStream fileInputStream2 = null;
        try {
            byte[] bArr = new byte[1024];
            if (str != null) {
                file2 = p0(str);
            } else {
                file2 = file;
            }
            fileInputStream = new FileInputStream(file2);
            int i10 = -1;
            int i11 = -1;
            int i12 = 0;
            boolean z11 = false;
            while (true) {
                try {
                    int read = fileInputStream.read(bArr);
                    if (read == i10) {
                        break;
                    }
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = i12;
                    while (true) {
                        if (i13 >= read) {
                            break;
                        }
                        if (bArr[i13] == 10) {
                            int i16 = i13 - i14;
                            int i17 = i16 + 1;
                            String str2 = new String(bArr, i14, i16);
                            if (str2.startsWith("WLS=")) {
                                if (strArr != null && strArr.length > 0) {
                                    strArr[0] = str2.substring(4);
                                }
                            } else if (str2.startsWith("WPS")) {
                                i11 = i15 + i17;
                                z11 = true;
                                break;
                            } else {
                                int indexOf = str2.indexOf(61);
                                if (indexOf != i10) {
                                    String substring = str2.substring(0, indexOf);
                                    String substring2 = str2.substring(indexOf + 1);
                                    if (substring2.length() > 0 && substring2.charAt(0) == '#') {
                                        try {
                                            intValue = Color.parseColor(substring2);
                                        } catch (Exception unused) {
                                            intValue = Utilities.z(substring2).intValue();
                                        }
                                    } else {
                                        intValue = Utilities.z(substring2).intValue();
                                    }
                                    int d10 = s9f.d(substring);
                                    if (d10 >= 0) {
                                        sparseIntArray.put(d10, intValue);
                                    }
                                }
                            }
                            i14 += i17;
                            i15 += i17;
                        }
                        i13++;
                        i10 = -1;
                    }
                    if (i12 == i15) {
                        break;
                    }
                    fileInputStream.getChannel().position(i15);
                    if (z11) {
                        break;
                    }
                    i12 = i15;
                    i10 = -1;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    z10 = true;
                    try {
                        mf4.g(th, true);
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e10) {
                                e = e10;
                                mf4.g(e, z10);
                                return sparseIntArray;
                            }
                        }
                        return sparseIntArray;
                    } catch (Throwable th3) {
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e11) {
                                mf4.g(e11, true);
                            }
                        }
                        throw th3;
                    }
                }
            }
            sparseIntArray.put(g5, i11);
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            fileInputStream.close();
        } catch (Exception e12) {
            e = e12;
            z10 = true;
            mf4.g(e, z10);
            return sparseIntArray;
        }
        return sparseIntArray;
    }

    public static bwb T(Context context) {
        return U(context, x0(null, u5, false), x0(null, v5, false));
    }

    public static float T0(float f10) {
        if (f10 < 0.0f && !I.o()) {
            return -f10;
        }
        return f10;
    }

    public static bwb U(Context context, int i10, int i11) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(2131232709).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        Drawable mutate2 = resources.getDrawable(2131232710).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(i11, mode));
        ?? stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, 16842908}, mutate2);
        stateListDrawable.addState(new int[]{16842908}, mutate2);
        stateListDrawable.addState(StateSet.WILD_CARD, mutate);
        return stateListDrawable;
    }

    public static Paint U0(String str) {
        if (Objects.equals(str, "paintDivider")) {
            return j0;
        }
        return (Paint) dm.get(str);
    }

    public static bwb V(Context context, int i10, int i11, int i12) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(i10).mutate();
        if (i11 != 0) {
            mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        }
        Drawable mutate2 = resources.getDrawable(i10).mutate();
        if (i12 != 0) {
            mutate2.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.MULTIPLY));
        }
        ?? stateListDrawable = new StateListDrawable();
        stateListDrawable.setEnterFadeDuration(1);
        stateListDrawable.setExitFadeDuration(200);
        stateListDrawable.addState(new int[]{16842913}, mutate2);
        stateListDrawable.addState(new int[0], mutate);
        return stateListDrawable;
    }

    public static Paint V0(String str, iwb iwbVar) {
        Paint e10;
        if (iwbVar != null && (e10 = iwbVar.e(str)) != null) {
            return e10;
        }
        return U0(str);
    }

    public static pg0 W(float f10, int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new dwb(i11, i12, i13, i14, f10));
    }

    public static Drawable W0(Context context, int i10, int i11) {
        if (context == null) {
            return null;
        }
        Drawable e10 = k10.e(context, i10);
        e10.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        return e10;
    }

    public static void X(Context context) {
        if (Q1 == null) {
            P1 = new TextPaint(1);
            Resources resources = context.getResources();
            Q1 = resources.getDrawable(2131232826).mutate();
            R1 = resources.getDrawable(2131232827).mutate();
            p();
        }
        P1.setTextSize(bm.M(16.0f));
    }

    public static Drawable X0(Context context, int i10, int i11) {
        return W0(context, i10, x0(null, i11, false));
    }

    public static pg0 Y(int i10, int i11, int i12) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new jwb(i11, i12));
    }

    public static android.graphics.drawable.Drawable Y0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwb.Y0(boolean):android.graphics.drawable.Drawable");
    }

    public static pg0 Z(int i10, int i11, int i12, int i13) {
        z.setColor(-1);
        float f10 = i12;
        float f11 = i13;
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), c0(bm.M(f10), bm.M(f11), i10), new jwb(f10, f11));
    }

    public static int Z0(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return i10 | (-16777216);
    }

    public static int a(float f10, float f11, int i10) {
        float[] O02 = O0(5);
        Color.colorToHSV(i10, O02);
        float f12 = O02[1];
        if (f12 > 0.1f && f12 < 0.9f) {
            O02[1] = r2f.a(f12 + f10, 0.0f, 1.0f);
        }
        O02[2] = r2f.a(O02[2] + f11, 0.0f, 1.0f);
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    public static pg0 a0(int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new jwb(i11, i12, i13, i14));
    }

    public static String a1(hwb hwbVar) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        if (hwbVar == null || TextUtils.isEmpty(hwbVar.c) || hwbVar.c.equals("d")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (hwbVar.i) {
            sb2.append("blur");
        }
        if (hwbVar.j) {
            if (sb2.length() > 0) {
                sb2.append("+");
            }
            sb2.append("motion");
        }
        int i10 = hwbVar.d;
        if (i10 == 0) {
            str3 = "https://attheme.org?slug=" + hwbVar.c;
        } else {
            String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i10 >> 16)) & 255), Integer.valueOf(((byte) (hwbVar.d >> 8)) & 255), Byte.valueOf((byte) (hwbVar.d & 255))).toLowerCase();
            int i11 = hwbVar.e;
            if (i11 != 0) {
                str = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i11 >> 16)) & 255), Integer.valueOf(((byte) (hwbVar.e >> 8)) & 255), Byte.valueOf((byte) (hwbVar.e & 255))).toLowerCase();
            } else {
                str = null;
            }
            int i12 = hwbVar.f;
            if (i12 != 0) {
                str2 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i12 >> 16)) & 255), Integer.valueOf(((byte) (hwbVar.f >> 8)) & 255), Byte.valueOf((byte) (hwbVar.f & 255))).toLowerCase();
            } else {
                str2 = null;
            }
            int i13 = hwbVar.g;
            if (i13 != 0) {
                str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i13 >> 16)) & 255), Integer.valueOf(((byte) (hwbVar.g >> 8)) & 255), Byte.valueOf((byte) (hwbVar.g & 255))).toLowerCase();
            }
            if (str != null) {
                if (str2 != null) {
                    if (str4 != null) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(lowerCase);
                        sb3.append("~");
                        sb3.append(str);
                        sb3.append("~");
                        sb3.append(str2);
                        lowerCase = k10.k(sb3, "~", str4);
                    } else {
                        lowerCase = lowerCase + "~" + str + "~" + str2;
                    }
                } else {
                    StringBuilder l10 = k10.l(bh4.p(lowerCase, "-", str), "&rotation=");
                    l10.append(hwbVar.h);
                    lowerCase = l10.toString();
                }
            }
            str3 = "https://attheme.org?slug=" + hwbVar.c + "&intensity=" + ((int) (hwbVar.k * 100.0f)) + "&bg_color=" + lowerCase;
        }
        if (sb2.length() > 0) {
            StringBuilder l11 = k10.l(str3, "&mode=");
            l11.append(sb2.toString());
            return l11.toString();
        }
        return str3;
    }

    public static int b(int i10, int i11) {
        float[] O02 = O0(5);
        Color.colorToHSV(i11, O02);
        float f10 = O02[0];
        float f11 = O02[1];
        Color.colorToHSV(i10, O02);
        O02[0] = f10;
        O02[1] = bm.U1(O02[1], f11, 0.25f);
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    public static ShapeDrawable b0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static iwb b1(iwb iwbVar) {
        if (iwbVar == null) {
            return null;
        }
        return iwbVar.i();
    }

    public static void c(String str, Drawable drawable, int i10) {
        bm.put(str, drawable);
        cm.put(str, Integer.valueOf(i10));
    }

    public static ShapeDrawable c0(int i10, int i11, int i12) {
        float f10 = i10;
        float f11 = i11;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f11, f11, f11, f11}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        return shapeDrawable;
    }

    public static boolean c1() {
        if (P && I.j0 != null) {
            return true;
        }
        return false;
    }

    public static void d(int i10, Paint paint, String str) {
        dm.put(str, paint);
        em.put(str, Integer.valueOf(i10));
    }

    public static InsetDrawable d0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        shapeDrawable.getPaint().setShadowLayer(bm.O(2.0f), 0.0f, bm.O(0.33f), r1(Color.alpha(i11) / 255.0f, 285212672));
        return new InsetDrawable((Drawable) shapeDrawable, bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
    }

    public static boolean d1() {
        if (Y != null) {
            return true;
        }
        return false;
    }

    public static void e(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        if (z10) {
            int i10 = ml;
            if (sparseIntArray.indexOfKey(i10) < 0) {
                sparseIntArray2.put(i10, r1(0.1f, -1));
            }
        }
        int[] iArr = fm;
        int i11 = ra;
        int i12 = sparseIntArray2.get(i11, iArr[i11]);
        int L12 = L1(sparseIntArray2);
        int i13 = ol;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, w(i12, z10, false));
        }
        int i14 = pl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, w(i12, z10, true));
        }
        int i15 = ql;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, w(L12, z10, false));
        }
        int i16 = rl;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            sparseIntArray2.put(i16, w(L12, z10, true));
        }
        int i17 = sl;
        if (sparseIntArray.indexOfKey(i17) < 0) {
            sparseIntArray2.put(i17, x(z10, false, true, i12));
        }
        int i18 = tl;
        if (sparseIntArray.indexOfKey(i18) < 0) {
            sparseIntArray2.put(i18, x(z10, true, true, L12));
        }
        int i19 = ul;
        if (sparseIntArray.indexOfKey(i19) < 0) {
            sparseIntArray2.put(i19, x(z10, false, false, i12));
        }
        int i20 = vl;
        if (sparseIntArray.indexOfKey(i20) < 0) {
            sparseIntArray2.put(i20, x(z10, true, false, L12));
        }
    }

    public static pg0 e0(int i10, int i11) {
        return f0(i10, i11, -1);
    }

    public static boolean e1(int i10) {
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        float f10 = O02[1];
        if (f10 > 0.1f && f10 < 0.9f) {
            return true;
        }
        return false;
    }

    public static void f(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        int[] iArr = fm;
        int i10 = ra;
        int i11 = sparseIntArray2.get(i10, iArr[i10]);
        int L12 = L1(sparseIntArray2);
        int i12 = gl;
        if (sparseIntArray.indexOfKey(i12) < 0) {
            sparseIntArray2.put(i12, y(i11, z10, false));
        }
        int i13 = hl;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, y(L12, z10, true));
        }
        int i14 = il;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, z(i11, z10, false));
        }
        int i15 = jl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, z(L12, z10, true));
        }
        int i16 = ll;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            int i17 = Rb;
            sparseIntArray2.put(i16, r1(0.2f, sparseIntArray2.get(i17, iArr[i17])));
        }
        if (z10) {
            int i18 = kl;
            if (sparseIntArray.indexOfKey(i18) < 0) {
                int i19 = Pd;
                sparseIntArray2.put(i18, r1(0.2f, sparseIntArray2.get(i19, iArr[i19])));
            }
        }
    }

    public static defpackage.pg0 f0(int r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwb.f0(int, int, int):pg0");
    }

    public static boolean f1(int i10) {
        if (jm.indexOfKey(i10) >= 0) {
            return true;
        }
        return false;
    }

    public static void g(Drawable drawable) {
        boolean z10;
        Bitmap bitmap;
        if (e2 == null) {
            return;
        }
        int i10 = jm.get(yd);
        if ((drawable instanceof kn7) && bna.o() != 0 && i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && X != (bitmap = ((kn7) drawable).h)) {
            X = bitmap;
            Bitmap bitmap2 = X;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            Y = new BitmapShader(bitmap2, tileMode, tileMode);
            if (Z == null) {
                Z = new Matrix();
            }
        }
        if (Y != null && i10 == 0 && z10) {
            ColorMatrix colorMatrix = new ColorMatrix();
            bm.i(colorMatrix, 2.5f);
            bm.o2(colorMatrix, 0.75f);
            e2.setShader(Y);
            e2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            e2.setAlpha(64);
            return;
        }
        Paint paint = e2;
        if (i10 == 0) {
            i10 = 1073741824;
        }
        paint.setColor(i10);
        e2.setColorFilter(null);
        e2.setShader(null);
    }

    public static pg0 g0(int i10, int i11) {
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), new ColorDrawable(i10), new ColorDrawable(i10));
    }

    public static boolean g1() {
        mwb mwbVar = I;
        if (!mwbVar.T || mwbVar.Z != n) {
            if (jm.indexOfKey(Ee) < 0 && f0 <= 0 && TextUtils.isEmpty(g0)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static void h() {
        Drawable drawable = d0;
        if (drawable != null) {
            i(drawable);
        }
    }

    public static pg0 h0(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(i11);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(ovalShape);
        shapeDrawable2.getPaint().setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i12}), shapeDrawable, shapeDrawable2);
    }

    public static boolean h1() {
        if (km != null) {
            return true;
        }
        return false;
    }

    public static void i(Drawable drawable) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f10;
        float f11;
        float f12;
        float f13;
        boolean z10;
        Bitmap bitmap;
        if (f2 == null) {
            return;
        }
        W = b0;
        a0 = c0;
        boolean z11 = bna.C0;
        int i17 = cd;
        int i18 = 0;
        if (z11) {
            int x02 = x0(null, ua, false);
            int x03 = x0(null, Ea, false);
            i11 = vo2.k(x03, x02);
            i12 = vo2.k(vo2.o(x03, Math.min(255, Color.alpha(x03) << 1)), x02);
            W = i11;
            a0 = i12;
        } else {
            int indexOfKey = jm.indexOfKey(i17);
            if (indexOfKey >= 0) {
                i10 = jm.valueAt(indexOfKey);
            } else {
                i10 = W;
            }
            i11 = i10;
            int indexOfKey2 = jm.indexOfKey(dd);
            if (indexOfKey2 >= 0) {
                i12 = jm.valueAt(indexOfKey2);
            } else {
                i12 = a0;
            }
        }
        if (!z11 && ((((z10 = drawable instanceof kn7)) || (drawable instanceof BitmapDrawable)) && bna.o() != 0 && be6.e(32))) {
            if (z10) {
                bitmap = ((kn7) drawable).h;
            } else {
                if (drawable instanceof BitmapDrawable) {
                    WeakReference weakReference = ym;
                    if (weakReference != null && weakReference.get() == drawable) {
                        bitmap = zm;
                    } else {
                        WeakReference weakReference2 = ym;
                        if (weakReference2 != null) {
                            weakReference2.clear();
                        }
                        ym = null;
                        if (drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
                            ym = new WeakReference(drawable);
                            int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
                            drawable.setBounds(0, 0, intrinsicWidth, 24);
                            ColorFilter colorFilter = drawable.getColorFilter();
                            ColorMatrix colorMatrix = new ColorMatrix();
                            colorMatrix.setSaturation(1.3f);
                            bm.o2(colorMatrix, 0.94f);
                            drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                            drawable.draw(new Canvas(createBitmap));
                            drawable.setColorFilter(colorFilter);
                            Utilities.blurBitmap(createBitmap, 3);
                            zm = createBitmap;
                            bitmap = createBitmap;
                        } else {
                            zm = null;
                        }
                    }
                }
                bitmap = null;
            }
            if (X != bitmap) {
                X = bitmap;
                Bitmap bitmap2 = X;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                Y = new BitmapShader(bitmap2, tileMode, tileMode);
                if (Build.VERSION.SDK_INT >= 33) {
                    Y.setFilterMode(2);
                }
                if (Z == null) {
                    Z = new Matrix();
                }
            }
            C1(-1, Y3);
            C1(-1, H3);
            C1(-1, I3);
            C1(-1, J3);
            C1(-1, K3);
            s2.setColor(-1);
            t2.setColor(-1);
            u2.setColor(-1);
            s2.linkColor = -1;
            v2.setColor(-1);
            Q2.setColor(-1);
            C1(-1, C4);
            C1(-1, q4);
            C1(-1, r4);
            C1(-1, u4);
            C1(-1, x4);
            C1(-1, y4);
            C1(-1, A4);
            C1(-1, z4);
            C1(-1, v4);
        } else {
            X = null;
            Y = null;
            if (z11) {
                i15 = Fa;
                i13 = Ga;
                i14 = i15;
            } else {
                int i19 = Zc;
                int i20 = ad;
                i13 = bd;
                i14 = i19;
                i15 = i20;
            }
            D1(i14, Y3);
            D1(i14, H3);
            D1(i14, I3);
            D1(i14, J3);
            D1(i14, K3);
            s2.setColor(x0(null, i14, false));
            t2.setColor(x0(null, i14, false));
            u2.setColor(x0(null, i14, false));
            s2.linkColor = x0(null, i15, false);
            v2.setColor(x0(null, i14, false));
            D1(i13, C4);
            D1(i13, q4);
            D1(i13, r4);
            D1(i13, u4);
            D1(i13, x4);
            D1(i13, y4);
            D1(i13, A4);
            D1(i13, z4);
            D1(i13, v4);
            TextPaint textPaint = Q2;
            if (z11) {
                i16 = Ha;
            } else {
                i16 = Ed;
            }
            textPaint.setColor(x0(null, i16, false));
            Drawable drawable2 = s4;
            if (z11) {
                D1(i13, drawable2);
                D1(i13, t4);
            } else {
                if (drawable2 != null) {
                    drawable2.setColorFilter(null);
                }
                Drawable drawable3 = t4;
                if (drawable3 != null) {
                    drawable3.setColorFilter(null);
                }
            }
        }
        f2.setColor(i11);
        g2.setColor(i12);
        if (Y != null && (jm.indexOfKey(i17) < 0 || (drawable instanceof kn7) || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix2 = new ColorMatrix();
            if (drawable instanceof kn7) {
                float f14 = -0.06f;
                if (((kn7) drawable).s >= 0.0f) {
                    colorMatrix2.setSaturation(1.6f);
                    if (I.o()) {
                        f13 = 0.97f;
                    } else {
                        f13 = 0.92f;
                    }
                    bm.o2(colorMatrix2, f13);
                    if (I.o()) {
                        f14 = 0.12f;
                    }
                    bm.h(colorMatrix2, f14);
                } else {
                    colorMatrix2.setSaturation(1.1f);
                    if (I.o()) {
                        f12 = 0.4f;
                    } else {
                        f12 = 0.8f;
                    }
                    bm.o2(colorMatrix2, f12);
                    if (I.o()) {
                        f14 = 0.08f;
                    }
                    bm.h(colorMatrix2, f14);
                }
            } else {
                colorMatrix2.setSaturation(1.6f);
                if (I.o()) {
                    f10 = 0.9f;
                } else {
                    f10 = 0.84f;
                }
                bm.o2(colorMatrix2, f10);
                if (I.o()) {
                    f11 = -0.04f;
                } else {
                    f11 = 0.06f;
                }
                bm.h(colorMatrix2, f11);
            }
            f2.setFilterBitmap(true);
            f2.setShader(Y);
            f2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
            f2.setAlpha(255);
            g2.setFilterBitmap(true);
            g2.setShader(Y);
            ColorMatrix colorMatrix3 = new ColorMatrix(colorMatrix2);
            bm.i(colorMatrix3, 0.26f);
            j1();
            bm.o2(colorMatrix3, 0.92f);
            g2.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
            g2.setAlpha(255);
            h2.setAlpha(0);
            return;
        }
        f2.setColorFilter(null);
        f2.setShader(null);
        g2.setColorFilter(null);
        g2.setShader(null);
        Paint paint = h2;
        if (!z11) {
            i18 = 21;
        }
        paint.setAlpha(i18);
    }

    public static pg0 i0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        float f10 = i10;
        float f11 = i11;
        float f12 = i12;
        float f13 = i13;
        float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.setPadding(0, 0, 0, 0);
        shapeDrawable.getPaint().setColor(i14);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable2.getPaint().setColor(i16);
        shapeDrawable2.setPadding(0, 0, 0, 0);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i15}), shapeDrawable, shapeDrawable2);
    }

    public static boolean i1(iwb iwbVar) {
        if (iwbVar != null) {
            return iwbVar.f();
        }
        return bna.C0;
    }

    public static void j(boolean z10, boolean z11) {
        if (o2 != null && m3 != null && !z10) {
            K2.setColor(x0(null, Ad, false));
            J2.setColor(x0(null, zd, false));
            Q2.setColor(x0(null, Ed, false));
            U1.setColor(x0(null, Ce, false));
            V1.setColor(x0(null, Dc, false));
            W1.setColor(x0(null, De, false));
            b2.setColor(x0(null, wd, false));
            Paint paint = c2;
            int i10 = pa;
            paint.setColor(x0(null, i10, false));
            d2.setColor(x0(null, i10, false));
            TextPaint textPaint = s2;
            int i11 = Zc;
            textPaint.setColor(x0(null, i11, false));
            t2.setColor(x0(null, i11, false));
            u2.setColor(x0(null, i11, false));
            s2.linkColor = x0(null, ad, false);
            v2.setColor(x0(null, i11, false));
            f3.setColor(x0(null, G6, false));
            Paint paint2 = j2;
            int i12 = Je;
            paint2.setColor(x0(null, i12, false));
            i2.setColor(x0(null, nd, false));
            D1(be, h3);
            n97 n97Var = m3;
            int i13 = ra;
            D1(i13, n97Var);
            n97 n97Var2 = n3;
            int i14 = Uc;
            D1(i14, n97Var2);
            D1(i13, q3);
            D1(i14, r3);
            D1(Ab, y3);
            D1(Bb, z3);
            Drawable drawable = A3;
            int i15 = Cb;
            D1(i15, drawable);
            Drawable drawable2 = B3;
            int i16 = Db;
            D1(i16, drawable2);
            D1(i15, C3);
            D1(i16, D3);
            Drawable drawable3 = F3;
            int i17 = jd;
            D1(i17, drawable3);
            D1(i17, G3);
            D1(i11, H3);
            D1(i11, I3);
            D1(i11, J3);
            D1(i11, K3);
            D1(i11, L3);
            Drawable drawable4 = q4;
            int i18 = bd;
            D1(i18, drawable4);
            D1(i18, r4);
            D1(i18, u4);
            D1(i18, x4);
            D1(i18, y4);
            Drawable drawable5 = A4;
            int i19 = gd;
            D1(i19, drawable5);
            D1(i18, z4);
            D1(i18, v4);
            Drawable drawable6 = M3;
            int i20 = od;
            D1(i20, drawable6);
            Drawable drawable7 = N3;
            int i21 = pd;
            D1(i21, drawable7);
            Drawable drawable8 = O3;
            int i22 = Ib;
            D1(i22, drawable8);
            Drawable drawable9 = P3;
            int i23 = Jb;
            D1(i23, drawable9);
            D1(i20, Q3);
            D1(i21, R3);
            D1(i22, S3);
            D1(i23, T3);
            D1(i20, U3);
            D1(i21, V3);
            D1(i22, W3);
            D1(i23, X3);
            Drawable drawable10 = Z3;
            int i24 = qd;
            D1(i24, drawable10);
            D1(i11, Y3);
            D1(i24, a4);
            D1(i24, b4);
            D1(rd, c4);
            D1(sd, d4);
            D1(Kb, e4);
            D1(Lb, f4);
            D1(td, g4);
            Drawable drawable11 = i4;
            int i25 = Mb;
            D1(i25, drawable11);
            Drawable drawable12 = h4;
            int i26 = ud;
            D1(i26, drawable12);
            D1(xd, j4);
            D1(fd, k4);
            D1(i19, l4);
            Drawable drawable13 = m4;
            int i27 = yf;
            D1(i27, drawable13);
            D1(i27, n4);
            D1(i27, o4);
            D1(i26, B4);
            D1(i18, C4);
            D1(i26, D4);
            Drawable drawable14 = E4;
            int i28 = tf;
            D1(i28, drawable14);
            D1(i28, F4);
            for (int i29 = 0; i29 < 2; i29++) {
                D1(i26, G4[i29]);
                D1(vd, H4[i29]);
                D1(i25, I4[i29]);
                D1(Nb, J4[i29]);
            }
            D1(zb, O4);
            Drawable drawable15 = P4;
            int i30 = r7;
            D1(i30, drawable15);
            D1(qa, Q4);
            D1(i30, V4);
            Drawable drawable16 = W4;
            int i31 = sj;
            D1(i31, drawable16);
            D1(i30, X4);
            D1(i31, Y4);
            int i32 = 0;
            while (true) {
                oab[] oabVarArr = u3;
                if (i32 >= oabVarArr.length) {
                    break;
                }
                D1(p9, oabVarArr[i32]);
                i32++;
            }
            for (int i33 = 0; i33 < 5; i33++) {
                Drawable[][] drawableArr = U4;
                B1(drawableArr[i33][0], x0(null, Ze, false), false);
                B1(drawableArr[i33][0], x0(null, ld, false), true);
                B1(drawableArr[i33][1], x0(null, af, false), false);
                B1(drawableArr[i33][1], x0(null, md, false), true);
            }
            Drawable[] drawableArr2 = T4;
            B1(drawableArr2[0], x0(null, jf, false), false);
            B1(drawableArr2[0], x0(null, kf, false), true);
            B1(drawableArr2[1], x0(null, Hc, false), false);
            B1(drawableArr2[1], x0(null, Ic, false), true);
            Drawable[] drawableArr3 = S4;
            C1(x0(null, hf, false), drawableArr3[0]);
            C1(x0(null, Gc, false), drawableArr3[1]);
            Drawable[] drawableArr4 = M4;
            C1(x0(null, Bd, false), drawableArr4[0]);
            C1(x0(null, Ob, false), drawableArr4[1]);
            Drawable[] drawableArr5 = N4;
            C1(x0(null, i20, false), drawableArr5[0]);
            C1(x0(null, i22, false), drawableArr5[1]);
            D1(Ke, i3);
            D1(i12, j3);
            int i34 = -1;
            if (x0(null, qc, false) == -1) {
                i34 = x0(null, rb, false);
            }
            C1(i34, K4[1]);
            C1(i34, L4[1]);
            C1(x0(null, da, false), R4);
            if (!z11 && !b) {
                h();
                g(d0);
            } else if (bna.C0 && !b) {
                h();
            }
        }
    }

    public static boolean j0(mwb mwbVar, lwb lwbVar, boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (lwbVar == null || mwbVar == null || mwbVar.c0 == null) {
            return false;
        }
        int i10 = lwbVar.a;
        if (i10 == mwbVar.Z) {
            z11 = true;
        } else {
            z11 = false;
        }
        mwbVar.b0.remove(i10);
        mwbVar.c0.remove(lwbVar);
        TLRPC.TL_theme tL_theme = lwbVar.r;
        if (tL_theme != null) {
            mwbVar.d0.remove(tL_theme.id);
        }
        hwb hwbVar = lwbVar.y;
        if (hwbVar != null) {
            hwbVar.a();
        }
        if (z11) {
            mwbVar.u(((lwb) mwbVar.c0.get(0)).a);
        }
        if (z10) {
            z1(mwbVar, true, false, false, false, false);
            if (lwbVar.r != null) {
                xi7 s12 = xi7.s1(lwbVar.t);
                if (z11 && mwbVar == J) {
                    z12 = true;
                }
                s12.J4(mwbVar, lwbVar, z12, true);
            }
        }
        return z11;
    }

    public static boolean j1() {
        return I.o();
    }

    public static void k() {
        Paint paint = j0;
        if (paint == null) {
            return;
        }
        paint.setColor(x0(null, d7, false));
        l0.setColor(x0(null, K6, false));
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = q0;
            int length = drawableArr.length;
            int i11 = J7;
            if (i10 < length) {
                D1(i11, drawableArr[i10]);
                i10++;
            } else {
                ia9 ia9Var = u1;
                ia9Var.a0 = true;
                int i12 = M7;
                ia9Var.M(x0(null, i12, true), "Arrow1");
                u1.M(x0(null, i12, true), "Arrow2");
                u1.M(x0(null, i11, true), "Box2");
                u1.M(x0(null, i11, true), "Box1");
                u1.j();
                C1 = false;
                u1.F(true);
                ia9 ia9Var2 = x1;
                ia9Var2.a0 = true;
                int i13 = e9;
                ia9Var2.M(x0(null, i13, true), "Arrow");
                x1.M(x0(null, i13, true), "Line");
                x1.j();
                ia9 ia9Var3 = y1;
                ia9Var3.a0 = true;
                ia9Var3.M(x0(null, i13, true), "Arrow");
                y1.M(x0(null, i13, true), "Line");
                y1.j();
                ia9 ia9Var4 = z1;
                ia9Var4.a0 = true;
                int i14 = c9;
                ia9Var4.M(x0(null, i14, true), "Line 1");
                z1.M(x0(null, i14, true), "Line 2");
                z1.M(x0(null, i14, true), "Line 3");
                z1.M(x0(null, i13, true), "Cup Red");
                z1.M(x0(null, i13, true), "Box");
                z1.j();
                B1 = false;
                ia9 ia9Var5 = v1;
                ia9Var5.a0 = true;
                ia9Var5.M(x0(null, i14, true), "Arrow");
                v1.M(x0(null, i13, true), "Box2");
                v1.M(x0(null, i13, true), "Box1");
                v1.j();
                A1 = false;
                ia9 ia9Var6 = w1;
                ia9Var6.a0 = true;
                ia9Var6.M(x0(null, i13, true), "Arrow1");
                w1.M(x0(null, d9, true), "Arrow2");
                w1.M(x0(null, i13, true), "Box2");
                w1.M(x0(null, i13, true), "Box1");
                w1.j();
                int x02 = x0(null, G6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                v3 = new PorterDuffColorFilter(x02, mode);
                w3 = new PorterDuffColorFilter(x0(null, Wc, false), mode);
                ct8.d().b();
                return;
            }
        }
    }

    public static mwb k0(File file, String str, TLRPC.TL_theme tL_theme) {
        String[] split;
        try {
            mwb mwbVar = new mwb();
            mwbVar.a = str;
            mwbVar.G = tL_theme;
            mwbVar.b = file.getAbsolutePath();
            mwbVar.F = njc.t0;
            String[] strArr = new String[1];
            G(S0(new File(mwbVar.b), null, strArr), mwbVar);
            if (!TextUtils.isEmpty(strArr[0])) {
                String str2 = strArr[0];
                mwbVar.c = k4d.d(str2).getAbsolutePath();
                Uri parse = Uri.parse(str2);
                mwbVar.e = parse.getQueryParameter("slug");
                String queryParameter = parse.getQueryParameter("mode");
                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                    for (int i10 = 0; i10 < split.length; i10++) {
                        if ("blur".equals(split[i10])) {
                            mwbVar.h = true;
                        } else if ("motion".equals(split[i10])) {
                            mwbVar.n = true;
                        }
                    }
                }
                String queryParameter2 = parse.getQueryParameter("intensity");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String queryParameter3 = parse.getQueryParameter("bg_color");
                        if (!TextUtils.isEmpty(queryParameter3)) {
                            mwbVar.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                            if (queryParameter3.length() >= 13 && bm.T1(queryParameter3.charAt(6))) {
                                mwbVar.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                            }
                            if (queryParameter3.length() >= 20 && bm.T1(queryParameter3.charAt(13))) {
                                mwbVar.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                            }
                            if (queryParameter3.length() == 27 && bm.T1(queryParameter3.charAt(20))) {
                                mwbVar.x = Integer.parseInt(queryParameter3.substring(21), 16) | (-16777216);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        String queryParameter4 = parse.getQueryParameter("rotation");
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            mwbVar.y = Utilities.z(queryParameter4).intValue();
                        }
                    } catch (Exception unused2) {
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        mwbVar.E = Utilities.z(queryParameter2).intValue();
                    }
                    if (mwbVar.E == 0) {
                        mwbVar.E = 50;
                    }
                }
                return mwbVar;
            }
            g0 = null;
            return mwbVar;
        } catch (Exception e10) {
            mf4.g(e10, true);
            return null;
        }
    }

    public static boolean k1() {
        return !I.o();
    }

    public static void l(boolean z10) {
        mwb mwbVar;
        if (M == null) {
            if (z10) {
                mwb mwbVar2 = I;
                mwb mwbVar3 = J;
                if (mwbVar2 != mwbVar3) {
                    if (mwbVar2 == null || (mwbVar3 != null && mwbVar2.o() != J.o())) {
                        R = true;
                        i = SystemClock.elapsedRealtime();
                        Q = true;
                        K1(J, true, -1, null);
                        Q = false;
                        return;
                    }
                    return;
                }
                return;
            }
            mwb mwbVar4 = K;
            if (mwbVar4 != null && mwbVar4.o() && o != 0 && (mwbVar = L) != null) {
                mwbVar4 = mwbVar;
            }
            mwb mwbVar5 = I;
            if (mwbVar5 != mwbVar4) {
                if (mwbVar5 == null || (mwbVar4 != null && mwbVar5.o() != mwbVar4.o())) {
                    R = false;
                    i = SystemClock.elapsedRealtime();
                    Q = true;
                    K1(mwbVar4, true, -1, null);
                    Q = false;
                }
            }
        }
    }

    public static Paint l0(int i10) {
        Paint paint = Dm;
        if (paint.getColor() != i10) {
            paint.setColor(i10);
        }
        return paint;
    }

    public static boolean l1(lwb lwbVar) {
        mwb mwbVar = lwbVar.b;
        if (mwbVar != null) {
            if (mwbVar.k().equals("Blue") && lwbVar.a == 99) {
                return true;
            }
            if (lwbVar.b.k().equals("Day") && lwbVar.a == 9) {
                return true;
            }
            if ((lwbVar.b.k().equals("Night") || lwbVar.b.k().equals("Dark Blue")) && lwbVar.a == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void m(Paint paint) {
        paint.setShadowLayer(bm.O(1.0f), 0.0f, bm.O(0.33f), a);
    }

    public static Bitmap m0(String str, TLRPC.Document document, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        co5 c10 = co5.c(str);
        e4d d10 = s4d.d(str);
        if (d10 == null && document != null) {
            hf4.H(njc.t0);
            File L10 = hf4.L(document, null, true, true);
            if (L10.exists()) {
                d10 = s4d.e(c10, new mgb(L10, (byte) 2));
            }
        }
        if (d10 != null) {
            return d10.a;
        }
        int i10 = njc.t0;
        xvb xvbVar = new xvb(z10, str, (byte) 0);
        er3 er3Var = q4d.e;
        bm.f3(new u1c(i10, str, xvbVar, (byte) 8));
        return null;
    }

    public static void m1(int i10, boolean z10) {
        boolean[] zArr = C;
        if (!zArr[i10]) {
            if ((z10 || Math.abs((System.currentTimeMillis() / 1000) - D[i10]) >= 3600) && njc.h(i10).o()) {
                zArr[i10] = true;
                TL_account.getThemes getthemes = new TL_account.getThemes();
                getthemes.format = "android";
                if (!dy6.d0(i10).B0.isEmpty()) {
                    getthemes.hash = E[i10];
                }
                if (o21.a) {
                    Log.i("theme", "loading remote themes, hash " + getthemes.hash);
                }
                ConnectionsManager.getInstance(i10).sendRequest(getthemes, new nx0(i10, (byte) 6));
            }
        }
    }

    public static void n() {
        if (A0 == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = p9;
            int i12 = g9;
            int i13 = Z8;
            int i14 = X8;
            if (i10 < 2) {
                A0[i10].setColor(x0(null, i14, false));
                B0[i10].setColor(x0(null, i13, false));
                TextPaint textPaint = E0[i10];
                int x02 = x0(null, i12, false);
                textPaint.linkColor = x02;
                textPaint.setColor(x02);
                G0[i10].setColor(x0(null, i11, false));
                i10++;
            } else {
                C0.setColor(x0(null, i14, false));
                D0.setColor(x0(null, i13, false));
                TextPaint textPaint2 = F0;
                int x03 = x0(null, m9, false);
                textPaint2.linkColor = x03;
                textPaint2.setColor(x03);
                t0.setColor(x0(null, t9, false));
                u0.setColor(x0(null, s9, false));
                H0.setColor(x0(null, q9, false));
                I0.setColor(x0(null, r9, false));
                TextPaint textPaint3 = J0;
                int i15 = Xl;
                textPaint3.setColor(x0(null, i15, false));
                TextPaint textPaint4 = K0;
                int i16 = W8;
                textPaint4.setColor(x0(null, i16, false));
                L0.setColor(x0(null, i16, false));
                TextPaint textPaint5 = M0;
                int i17 = f9;
                textPaint5.setColor(x0(null, i17, false));
                N0.setColor(x0(null, i17, false));
                Paint paint = v0;
                int i18 = U8;
                paint.setColor(x0(null, i18, false));
                Paint paint2 = x0;
                int i19 = V8;
                paint2.setColor(x0(null, i19, false));
                y0.setColor(x0(null, i11, false));
                w0.setColor(x0(null, x9, false));
                O0.setColor(x0(null, p6, false));
                P0.setColor(x0(null, A6, false));
                D1(a9, Z0);
                Drawable drawable = a1;
                int i20 = b9;
                D1(i20, drawable);
                D1(u9, S0);
                D1(G6, R0);
                Drawable drawable2 = U0;
                int i21 = v9;
                D1(i21, drawable2);
                D1(i21, V0);
                D1(w9, W0);
                D1(y9, X0);
                D1(i20, j1);
                D1(i20, k1);
                D1(i15, l1);
                D1(i20, Y0);
                Drawable drawable3 = b1;
                int i22 = B9;
                D1(i22, drawable3);
                D1(i22, c1);
                D1(i22, d1);
                D1(i18, m1);
                D1(Z5, n1);
                D1(ok, o1);
                D1(i19, p1);
                D1(i19, q1);
                D1(i19, r1);
                D1(i12, t1);
                D1(z9, e1);
                D1(A9, i1);
                D1(A8, s1);
                v1a v1aVar = f1;
                int i23 = j9;
                D1(i23, v1aVar);
                D1(i23, g1);
                D1(i23, h1);
                return;
            }
        }
    }

    public static ColorFilter n0(iwb iwbVar) {
        if (iwbVar != null) {
            return iwbVar.d();
        }
        return v3;
    }

    public static Bitmap n1(FileInputStream fileInputStream, int i10) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            long j10 = i10;
            fileInputStream.getChannel().position(j10);
            BitmapFactory.decodeStream(fileInputStream, null, options);
            if (options.outWidth > 0 && options.outHeight > 0) {
                Point point = bm.q;
                long j11 = (point.x << 1) * point.y;
                int i11 = 1;
                while ((options.outWidth / i11) * (options.outHeight / i11) > j11) {
                    i11 <<= 1;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = i11;
                fileInputStream.getChannel().position(j10);
                return BitmapFactory.decodeStream(fileInputStream, null, options);
            }
            try {
                fileInputStream.close();
            } catch (Exception unused) {
            }
            return null;
        } catch (Throwable th2) {
            try {
                mf4.g(th2, true);
                try {
                    fileInputStream.close();
                } catch (Exception unused2) {
                }
                return null;
            } finally {
                try {
                    fileInputStream.close();
                } catch (Exception unused3) {
                }
            }
        }
    }

    public static void o() {
        mwb mwbVar;
        mwb mwbVar2 = M;
        if (mwbVar2 == null) {
            return;
        }
        O = false;
        if (R && (mwbVar = J) != null) {
            t(mwbVar, true, true);
        } else if (!P) {
            t(mwbVar2, true, false);
        }
        P = false;
        M = null;
        E(false);
    }

    public static w50 o0(pa7 pa7Var) {
        HashMap hashMap = e5;
        if (hashMap != null && pa7Var != null) {
            return (w50) hashMap.get(pa7Var);
        }
        return null;
    }

    public static void o1(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwb.o1(boolean):void");
    }

    public static void p() {
        if (Q1 == null) {
            return;
        }
        P1.setColor(x0(null, G6, false));
        P1.linkColor = x0(null, J6, false);
        D1(oi, Q1);
        D1(pi, R1);
    }

    public static File p0(String str) {
        long j10;
        File file = new File(a.h(), str);
        try {
            InputStream open = a.b.getAssets().open(str);
            j10 = open.available();
            open.close();
        } catch (Exception e10) {
            mf4.g(e10, true);
            j10 = 0;
        }
        if (!file.exists() || (j10 != 0 && file.length() != j10)) {
            try {
                InputStream open2 = a.b.getAssets().open(str);
                Typeface typeface = bm.a;
                bm.D(open2, new FileOutputStream(file));
                open2.close();
            } catch (Exception e11) {
                mf4.g(e11, true);
            }
        }
        return file;
    }

    public static Drawable p1(hwb hwbVar, String str, int i10, boolean z10, TLRPC.Document document, boolean z11) {
        boolean z12;
        boolean z13;
        boolean z14;
        Drawable drawable;
        ao2 H10 = H(I, hwbVar, jm, str, g0, f0, i10, S, z11, O, P, z10, document, false);
        Boolean bool = (Boolean) H10.d;
        if (bool != null) {
            z12 = bool.booleanValue();
        } else {
            z12 = h0;
        }
        h0 = z12;
        Boolean bool2 = (Boolean) H10.e;
        if (bool2 != null) {
            z13 = bool2.booleanValue();
        } else {
            z13 = i0;
        }
        i0 = z13;
        Boolean bool3 = (Boolean) H10.f;
        if (bool3 != null) {
            z14 = bool3.booleanValue();
        } else {
            z14 = V;
        }
        V = z14;
        Drawable drawable2 = (Drawable) H10.b;
        if (drawable2 != null) {
            drawable = drawable2;
        } else {
            drawable = d0;
        }
        d0 = drawable;
        int[] q10 = bm.q(drawable2);
        int i11 = q10[0];
        b0 = i11;
        W = i11;
        int i12 = q10[1];
        c0 = i12;
        a0 = i12;
        h();
        return drawable2;
    }

    public static void q(float f10, float f11, int i10, int i11) {
        r(X, Y, Z, i10, i11, f10, f11);
    }

    public static String q0(TLRPC.ThemeSettings themeSettings) {
        if (themeSettings == null) {
            return null;
        }
        TLRPC.BaseTheme baseTheme = themeSettings.base_theme;
        if (baseTheme instanceof TLRPC.TL_baseThemeClassic) {
            return "Blue";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeDay) {
            return "Day";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeTinted) {
            return "Dark Blue";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeArctic) {
            return "Arctic Blue";
        }
        if (!(baseTheme instanceof TLRPC.TL_baseThemeNight)) {
            return null;
        }
        return "Night";
    }

    public static void q1(int i10, int i11, int... iArr) {
        for (int i12 : iArr) {
            Am[i12] = (i10 << 16) | i11;
        }
    }

    public static void r(Bitmap bitmap, BitmapShader bitmapShader, Matrix matrix, int i10, int i11, float f10, float f11) {
        if (bitmapShader != null && matrix != null) {
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            float f12 = i10;
            float f13 = i11;
            float max = Math.max(f12 / width, f13 / height);
            matrix.reset();
            matrix.setTranslate(((f12 - (width * max)) / 2.0f) - f10, ((f13 - (height * max)) / 2.0f) - f11);
            matrix.preScale(max, max);
            bitmapShader.setLocalMatrix(matrix);
        }
    }

    public static Drawable r0() {
        Drawable s02 = s0();
        if (s02 == null && d != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Utilities.i.b(new wp3(countDownLatch, (byte) 1));
            try {
                countDownLatch.await();
            } catch (Exception e10) {
                mf4.g(e10, true);
            }
            return s0();
        }
        return s02;
    }

    public static int r1(float f10, int i10) {
        if (f10 == 1.0f) {
            return i10;
        }
        return vo2.o(i10, r2f.b((int) (Color.alpha(i10) * f10), 0, 255));
    }

    public static void s(View view, View view2, iwb iwbVar) {
        if (view != null && view2 != null) {
            int[] iArr = xm;
            view.getLocationOnScreen(iArr);
            int i10 = iArr[0];
            int i11 = iArr[1];
            view2.getLocationOnScreen(iArr);
            if (view2 instanceof tyb) {
                Bitmap bitmap = X;
                if (bitmap != null) {
                    float width = bitmap.getWidth();
                    i10 = (int) ((((view2.getMeasuredWidth() - (Math.max(view2.getMeasuredWidth() / width, view2.getMeasuredHeight() / X.getHeight()) * width)) / 2.0f) - ((tyb) view2).J) + i10);
                } else {
                    i10 = (int) (i10 + (-((tyb) view2).J));
                }
                i11 = (int) (i11 + (-((tyb) view2).K));
            }
            if (iwbVar != null) {
                iwbVar.c(i10, i11 - iArr[1], view2.getMeasuredWidth(), view2.getMeasuredHeight());
                return;
            }
            q(i10, i11 - iArr[1], view2.getMeasuredWidth(), view2.getMeasuredHeight());
        }
    }

    public static Drawable s0() {
        Drawable drawable = e0;
        if (drawable != null) {
            return drawable;
        }
        return d0;
    }

    public static int s1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwb.s1():int");
    }

    public static void t(mwb mwbVar, boolean z10, boolean z11) {
        SparseIntArray S02;
        String[] split;
        boolean z12;
        if (mwbVar != null) {
            um++;
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            try {
                if (mwbVar.b == null && mwbVar.d == null) {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit = xi7.e1().edit();
                        edit.remove("theme");
                        edit.commit();
                    }
                    im.clear();
                    f0 = 0;
                    g0 = null;
                    d0 = null;
                    e0 = null;
                } else {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit2 = xi7.e1().edit();
                        edit2.putString("theme", mwbVar.k());
                        edit2.apply();
                    }
                    String[] strArr = new String[1];
                    String str = mwbVar.d;
                    if (str != null) {
                        S02 = S0(null, str, null);
                        im = S02;
                    } else {
                        S02 = S0(new File(mwbVar.b), null, strArr);
                        im = S02;
                    }
                    f0 = S02.get(g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        g0 = str2;
                        String absolutePath = k4d.d(str2).getAbsolutePath();
                        try {
                            String str3 = mwbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(mwbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        mwbVar.c = absolutePath;
                        Uri parse = Uri.parse(g0);
                        mwbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i10 = 0; i10 < split.length; i10++) {
                                if ("blur".equals(split[i10])) {
                                    mwbVar.h = true;
                                } else if ("motion".equals(split[i10])) {
                                    mwbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        mwbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                mwbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                    mwbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                    mwbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                    mwbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                mwbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (mwbVar.c != null) {
                                new File(mwbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        mwbVar.c = null;
                        g0 = null;
                    }
                }
                if (!z11 && M == null) {
                    K = mwbVar;
                    if (I == J) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        T = 2000;
                        U = SystemClock.elapsedRealtime();
                        bm.g3(new lm6((byte) 5), 2100L);
                    }
                }
                I = mwbVar;
                t1(false, false);
            } catch (Exception e10) {
                mf4.g(e10, true);
            }
            if (M == null && z10 && !Q) {
                xi7.s1(mwbVar.F).J4(mwbVar, mwbVar.i(false), z11, false);
            }
        }
    }

    public static int t0(iwb iwbVar) {
        boolean z10 = iwbVar instanceof nz8;
        int i10 = d6;
        if (z10) {
            ProfileActivity profileActivity = ((nz8) iwbVar).a;
            int w02 = w0(i10, profileActivity.A0);
            float f10 = profileActivity.K5;
            if (f10 <= 0.0f) {
                return w02;
            }
            return vo2.f(f10, w02, 318767103);
        }
        return w0(i10, iwbVar);
    }

    public static void t1(boolean z10, boolean z11) {
        boolean z12;
        SparseIntArray clone = im.clone();
        lwb i10 = I.i(false);
        if (i10 != null) {
            z12 = i10.d(im, clone);
        } else {
            z12 = true;
        }
        f(im, clone, I.o());
        e(im, clone, I.o());
        lm = z12;
        jm = clone;
        if (!z11) {
            u1(!(LaunchActivity.Q() instanceof kw1));
        }
        k();
        n();
        p();
        j(false, z10);
        bm.f3(new so3((byte) 5, !O));
    }

    public static mwb u(File file, String str, TLRPC.TL_theme tL_theme, boolean z10) {
        File file2;
        String str2;
        try {
            if (!str.toLowerCase().endsWith(".attheme")) {
                str = str.concat(".attheme");
            }
            if (z10) {
                dv7.e().k(dv7.z4, new Object[0]);
                mwb mwbVar = new mwb();
                mwbVar.a = str;
                mwbVar.G = tL_theme;
                mwbVar.b = file.getAbsolutePath();
                mwbVar.F = njc.t0;
                M = C0();
                O = true;
                P = false;
                t(mwbVar, false, false);
                return mwbVar;
            }
            if (tL_theme != null) {
                str2 = "remote" + tL_theme.id;
                file2 = new File(a.h(), str2.concat(".attheme"));
            } else {
                file2 = new File(a.h(), str);
                str2 = str;
            }
            if (!bm.E(file, file2)) {
                o();
                return null;
            }
            M = null;
            O = false;
            P = false;
            HashMap hashMap = H;
            mwb mwbVar2 = (mwb) hashMap.get(str2);
            if (mwbVar2 == null) {
                mwbVar2 = new mwb();
                mwbVar2.a = str;
                mwbVar2.F = njc.t0;
                ArrayList arrayList = F;
                arrayList.add(mwbVar2);
                G.add(mwbVar2);
                Collections.sort(arrayList, new hma((byte) 10));
            } else {
                hashMap.remove(str2);
            }
            mwbVar2.G = tL_theme;
            mwbVar2.b = file2.getAbsolutePath();
            hashMap.put(mwbVar2.k(), mwbVar2);
            y1(true, false);
            t(mwbVar2, true, false);
            return mwbVar2;
        } catch (Exception e10) {
            mf4.g(e10, true);
            return null;
        }
    }

    public static oab u0(int i10) {
        if (i10 < 0 || i10 > 5) {
            return null;
        }
        oab[] oabVarArr = u3;
        oab oabVar = oabVarArr[i10];
        if (oabVar != null) {
            return oabVar;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                oabVarArr[5] = new fj2();
                            }
                        } else {
                            oabVarArr[4] = new av9(true);
                        }
                    } else {
                        oabVarArr[3] = new qo8(null, true);
                    }
                } else {
                    oabVarArr[2] = new ega(true);
                }
            } else {
                oabVarArr[1] = new fj2(true);
            }
        } else {
            oabVarArr[0] = new qgc(true);
        }
        oab oabVar2 = oabVarArr[i10];
        oabVar2.d();
        oabVar2.b(x0(null, p9, false));
        return oabVar2;
    }

    public static void u1(boolean z10) {
        Drawable drawable = d0;
        if (drawable instanceof kn7) {
            S = ((kn7) drawable).g;
        } else {
            S = 0;
        }
        d0 = null;
        e0 = null;
        o1(z10);
    }

    public static int v(int i10, int i11) {
        float alpha = Color.alpha(i11) / 255.0f;
        float alpha2 = Color.alpha(i10) / 255.0f;
        float f10 = 1.0f - alpha;
        float f11 = (alpha2 * f10) + alpha;
        if (f11 == 0.0f) {
            return 0;
        }
        return Color.argb((int) (255.0f * f11), (int) ((((Color.red(i10) * alpha2) * f10) + (Color.red(i11) * alpha)) / f11), (int) ((((Color.green(i10) * alpha2) * f10) + (Color.green(i11) * alpha)) / f11), (int) ((((Color.blue(i10) * alpha2) * f10) + (Color.blue(i11) * alpha)) / f11));
    }

    public static int v0(int i10) {
        return x0(null, i10, false);
    }

    public static void v1(boolean z10) {
        if (z10) {
            P = false;
            u1(true);
            return;
        }
        I.v(null);
    }

    public static int w(int i10, boolean z10, boolean z11) {
        int i11;
        float f10;
        if (z10) {
            if (z11) {
                f10 = 0.22f;
            } else {
                f10 = 0.12f;
            }
            return r1(f10, -1);
        }
        if (z11) {
            i11 = -3813931;
        } else {
            i11 = -1972501;
        }
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        if (O02[1] > 0.02f) {
            return b(i11, i10);
        }
        return i11;
    }

    public static int w0(int i10, iwb iwbVar) {
        Integer z02;
        if (iwbVar != null) {
            if (iwbVar.f() && (z02 = z0(i10, iwbVar)) != null) {
                return z02.intValue();
            }
            return iwbVar.j(i10);
        }
        return x0(null, i10, false);
    }

    public static void w1() {
        SharedPreferences.Editor edit = xi7.e1().edit();
        edit.putInt("selectedAutoNightType", o);
        edit.putBoolean("autoNightScheduleByLocation", p);
        edit.putFloat("autoNightBrighnessThreshold", q);
        edit.putInt("autoNightDayStartTime", r);
        edit.putInt("autoNightDayEndTime", s);
        edit.putInt("autoNightSunriseTime", v);
        edit.putString("autoNightCityName", w);
        edit.putInt("autoNightSunsetTime", t);
        edit.putLong("autoNightLocationLatitude3", Double.doubleToRawLongBits(x));
        edit.putLong("autoNightLocationLongitude3", Double.doubleToRawLongBits(y));
        edit.putInt("autoNightLastSunCheckDay", u);
        mwb mwbVar = J;
        if (mwbVar != null) {
            edit.putString("nighttheme", mwbVar.k());
        } else {
            edit.remove("nighttheme");
        }
        edit.commit();
    }

    public static int x(boolean z10, boolean z11, boolean z12, int i10) {
        int i11;
        float f10;
        if (z10) {
            if (z12) {
                f10 = 0.62f;
            } else {
                f10 = 0.18f;
            }
            return r1(f10, -1);
        }
        if (z12) {
            i11 = -6380376;
        } else {
            i11 = -2565928;
        }
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        if (z11 && O02[1] > 0.02f) {
            return b(i11, i10);
        }
        return i11;
    }

    public static int x0(boolean[] zArr, int i10, boolean z10) {
        SparseIntArray sparseIntArray;
        int indexOfKey;
        Integer z02;
        if (bna.C0 && (z02 = z0(i10, null)) != null) {
            return z02.intValue();
        }
        if (!z10 && (sparseIntArray = km) != null && (indexOfKey = sparseIntArray.indexOfKey(i10)) >= 0) {
            return km.valueAt(indexOfKey);
        }
        return y0(jm, i10, zArr);
    }

    public static void x1(defpackage.mwb r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwb.x1(mwb, boolean, boolean, boolean):void");
    }

    public static int y(int i10, boolean z10, boolean z11) {
        float f10;
        if (z10 && z11) {
            return r1(0.07f, -1);
        }
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        if (z10) {
            O02[2] = Math.min(1.0f, O02[2] + 0.07f);
            if (z11) {
                O02[1] = Math.min(1.0f, O02[1] + 0.02f);
            }
        } else {
            float f11 = O02[2];
            if (z11) {
                f10 = 0.06f;
            } else {
                f10 = 0.03f;
            }
            O02[2] = Math.max(0.0f, f11 - f10);
            if (z11) {
                float f12 = O02[1];
                if (f12 > 0.02f) {
                    O02[1] = Math.min(1.0f, f12 + 0.02f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    public static int y0(android.util.SparseIntArray r7, int r8, boolean[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwb.y0(android.util.SparseIntArray, int, boolean[]):int");
    }

    public static void y1(boolean z10, boolean z11) {
        String str;
        boolean z12;
        ArrayList arrayList;
        Integer num;
        JSONObject jSONObject;
        int i10 = 0;
        SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
        if (z10) {
            JSONArray jSONArray = new JSONArray();
            int i11 = 0;
            while (true) {
                ArrayList arrayList2 = G;
                if (i11 >= arrayList2.size()) {
                    break;
                }
                mwb mwbVar = (mwb) arrayList2.get(i11);
                mwbVar.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("name", mwbVar.a);
                    jSONObject.put("path", mwbVar.b);
                    jSONObject.put("account", mwbVar.F);
                    TLRPC.TL_theme tL_theme = mwbVar.G;
                    if (tL_theme != null) {
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        mwbVar.G.serializeToStream(serializedData);
                        jSONObject.put("info", Utilities.f(serializedData.toByteArray()));
                    }
                    jSONObject.put("loaded", mwbVar.H);
                } catch (Exception e10) {
                    mf4.g(e10, true);
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONArray.put(jSONObject);
                }
                i11++;
            }
            edit.putString("themes2", jSONArray.toString());
        }
        for (int i12 = 0; i12 < 4; i12++) {
            StringBuilder sb2 = new StringBuilder("2remoteThemesHash");
            Object obj = "";
            if (i12 == 0) {
                num = "";
            } else {
                num = Integer.valueOf(i12);
            }
            sb2.append(num);
            edit.putLong(sb2.toString(), E[i12]);
            StringBuilder sb3 = new StringBuilder("lastLoadingThemesTime");
            if (i12 != 0) {
                obj = Integer.valueOf(i12);
            }
            sb3.append(obj);
            edit.putInt(sb3.toString(), D[i12]);
        }
        edit.putInt("lastLoadingCurrentThemeTime", B);
        edit.commit();
        if (z10) {
            while (i10 < 5) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                str = "Night";
                            } else {
                                str = "Day";
                            }
                        } else {
                            str = "Arctic Blue";
                        }
                    } else {
                        str = "Dark Blue";
                    }
                } else {
                    str = "Blue";
                }
                mwb mwbVar2 = (mwb) H.get(str);
                if (mwbVar2 != null && (arrayList = mwbVar2.c0) != null && !arrayList.isEmpty()) {
                    z12 = z11;
                    z1(mwbVar2, true, false, false, false, z12);
                } else {
                    z12 = z11;
                }
                i10++;
                z11 = z12;
            }
        }
    }

    public static int z(int i10, boolean z10, boolean z11) {
        float f10 = 0.14f;
        if (z10 && z11) {
            return r1(0.14f, -1);
        }
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        if (z10) {
            O02[2] = Math.min(1.0f, O02[2] + 0.14f);
            if (z11) {
                O02[1] = Math.min(1.0f, O02[1] + 0.03f);
            }
        } else {
            float f11 = O02[2];
            if (!z11) {
                f10 = 0.12f;
            }
            O02[2] = Math.max(0.0f, f11 - f10);
            if (z11) {
                float f12 = O02[1];
                if (f12 > 0.02f) {
                    O02[1] = Math.min(1.0f, f12 + 0.04f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    public static Integer z0(int i10, iwb iwbVar) {
        int i11;
        if (i1(iwbVar) && i10 >= 0 && i10 < (i11 = f5)) {
            if (Am == null) {
                Am = new int[i11];
                q1(2, Ma, jc, ec, Ib, Jb);
                q1(3, Ra, ee, fe, od, pd);
                q1(1, Na, Ab, Bb, Cb, Db, Eb, Fb);
                q1(1, Pa, Rb, Sb);
                q1(1, Qa, Tb, Ub, Vb, Wb);
                q1(1, bb, Mb, Nb, Ob, Pb, Qb, Qc, Yb, Zb, kc, wc, Gc, Kb, Lb, Kd, Xb, fc, gc);
                q1(1, cb, Ec, Fc, Hc, qc, tc);
                q1(1, db, Gb, Hb, Ic, hc, ic);
                q1(2, eb, xc, yc, Bc, Cc, lc, mc);
                q1(2, fb, nc, pc, rc, sc, uc, vc, zc, Ac, hl, ql);
                q1(2, gb, jl, ll);
                q1(1, Ua, je, ke);
                q1(1, Va, re);
                q1(1, Wa, pe, qe);
                q1(1, Xa, rk);
                q1(1, Ya, Jc);
                q1(1, Fa, Dd, Id, Od, Sd);
            }
            int i12 = Am[i10];
            if (i12 != 0) {
                int i13 = 65535 & i12;
                int i14 = i12 >> 16;
                int i15 = ua;
                if (i14 != 2) {
                    if (i14 != 3) {
                        return Integer.valueOf(w0(i13, iwbVar));
                    }
                    return Integer.valueOf(vo2.k(w0(i13, iwbVar), w0(i15, iwbVar)));
                }
                return Integer.valueOf(vo2.k(w0(i13, iwbVar), vo2.k(w0(La, iwbVar), w0(i15, iwbVar))));
            }
            return null;
        }
        return null;
    }

    public static void z1(mwb mwbVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15;
        if (z10) {
            SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
            if (!z12) {
                int size = mwbVar.c0.size();
                int max = Math.max(0, size - mwbVar.X);
                SerializedData serializedData = new SerializedData(((max << 4) + 2) << 2);
                serializedData.writeInt32(9);
                serializedData.writeInt32(max);
                for (int i10 = 0; i10 < size; i10++) {
                    lwb lwbVar = (lwb) mwbVar.c0.get(i10);
                    int i11 = lwbVar.a;
                    if (i11 >= 100) {
                        serializedData.writeInt32(i11);
                        serializedData.writeInt32(lwbVar.c);
                        serializedData.writeInt32(lwbVar.d);
                        serializedData.writeInt32(lwbVar.e);
                        serializedData.writeInt32(lwbVar.f);
                        serializedData.writeInt32(lwbVar.g);
                        serializedData.writeInt32(lwbVar.h);
                        serializedData.writeBool(lwbVar.i);
                        serializedData.writeInt64(lwbVar.j);
                        serializedData.writeInt64(lwbVar.k);
                        serializedData.writeInt64(lwbVar.l);
                        serializedData.writeInt64(lwbVar.m);
                        serializedData.writeInt32(lwbVar.n);
                        serializedData.writeInt64(0L);
                        serializedData.writeDouble(lwbVar.p);
                        serializedData.writeBool(lwbVar.q);
                        serializedData.writeString(lwbVar.o);
                        if (lwbVar.r != null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        serializedData.writeBool(z15);
                        if (lwbVar.r != null) {
                            serializedData.writeInt32(lwbVar.t);
                            lwbVar.r.serializeToStream(serializedData);
                        }
                    }
                }
                edit.putString("accents_" + mwbVar.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                if (!z14) {
                    dv7.e().k(dv7.v4, new Object[0]);
                }
                if (z13) {
                    xi7.s1(njc.t0).K4(mwbVar, mwbVar.i(false));
                }
            }
            edit.putInt("accent_current_" + mwbVar.d, mwbVar.Z);
            edit.commit();
        } else {
            if (mwbVar.a0 != -1) {
                if (z11) {
                    lwb lwbVar2 = (lwb) mwbVar.b0.get(mwbVar.Z);
                    mwbVar.b0.remove(lwbVar2.a);
                    mwbVar.c0.remove(lwbVar2);
                    TLRPC.TL_theme tL_theme = lwbVar2.r;
                    if (tL_theme != null) {
                        mwbVar.d0.remove(tL_theme.id);
                    }
                }
                mwbVar.Z = mwbVar.a0;
                lwb i12 = mwbVar.i(false);
                if (i12 != null) {
                    mwbVar.j0 = i12.y;
                } else {
                    mwbVar.j0 = null;
                }
            }
            if (I == mwbVar) {
                t1(false, false);
            }
        }
        mwbVar.a0 = -1;
    }
}
