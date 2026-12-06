package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
public final class at0 {
    public final SensorManager a;
    public Sensor b;
    public long c;
    public Sensor d;
    public long e;
    public Sensor f;
    public Sensor g;
    public long h;
    public Sensor i;
    public long j;
    public qw0 k;
    public boolean l;
    public k00 m;
    public k00 o;
    public k00 q;
    public ys0 s;
    public final ws0 n = new ws0(this, (byte) 0);
    public final ws0 p = new ws0(this, (byte) 1);
    public final xs0 r = new xs0(this);
    public final zs0 t = new zs0(this);

    public at0(Context context) {
        this.a = (SensorManager) context.getSystemService("sensor");
    }

    public static int a(long j) {
        if (j >= 160) {
            return 3;
        }
        if (j >= 60) {
            return 2;
        }
        return 1;
    }

    public final void b() {
        if (!this.l) {
            this.l = true;
            SensorManager sensorManager = this.a;
            if (sensorManager != null) {
                Sensor sensor = this.b;
                if (sensor != null) {
                    sensorManager.unregisterListener(this.n, sensor);
                }
                k00 k00Var = this.m;
                if (k00Var != null) {
                    ul.r(k00Var);
                    this.m = null;
                }
                Sensor sensor2 = this.d;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(this.p, sensor2);
                }
                k00 k00Var2 = this.o;
                if (k00Var2 != null) {
                    ul.r(k00Var2);
                    this.o = null;
                }
                Sensor sensor3 = this.g;
                xs0 xs0Var = this.r;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(xs0Var, sensor3);
                }
                Sensor sensor4 = this.f;
                if (sensor4 != null) {
                    sensorManager.unregisterListener(xs0Var, sensor4);
                }
                k00 k00Var3 = this.q;
                if (k00Var3 != null) {
                    ul.r(k00Var3);
                    this.q = null;
                }
                Sensor sensor5 = this.i;
                if (sensor5 != null) {
                    sensorManager.unregisterListener(this.t, sensor5);
                }
                ys0 ys0Var = this.s;
                if (ys0Var != null) {
                    ul.r(ys0Var);
                    this.s = null;
                }
            }
        }
    }

    public final boolean c(long j) {
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            if (this.b == null) {
                Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                this.b = defaultSensor;
                if (defaultSensor == null) {
                    return false;
                }
                this.c = j;
                if (!this.l) {
                    sensorManager.registerListener(this.n, defaultSensor, a(j));
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(long j) {
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            if (this.d == null) {
                Sensor defaultSensor = sensorManager.getDefaultSensor(4);
                this.d = defaultSensor;
                if (defaultSensor == null) {
                    return false;
                }
                this.e = j;
                if (!this.l) {
                    sensorManager.registerListener(this.p, defaultSensor, a(j));
                }
            }
            return true;
        }
        return false;
    }

    public final boolean e(long j, boolean z) {
        Sensor sensor;
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            zs0 zs0Var = this.t;
            xs0 xs0Var = this.r;
            if (z) {
                if (this.i != null) {
                    ys0 ys0Var = this.s;
                    if (ys0Var != null) {
                        ul.r(ys0Var);
                        this.s = null;
                    }
                    if (!this.l && (sensor = this.i) != null) {
                        sensorManager.unregisterListener(zs0Var, sensor);
                    }
                    this.i = null;
                }
                if (this.f == null || this.g == null) {
                    this.g = sensorManager.getDefaultSensor(1);
                    Sensor defaultSensor = sensorManager.getDefaultSensor(2);
                    this.f = defaultSensor;
                    Sensor sensor2 = this.g;
                    if (sensor2 != null && defaultSensor != null) {
                        this.h = j;
                        if (!this.l) {
                            sensorManager.registerListener(xs0Var, sensor2, a(j));
                            sensorManager.registerListener(xs0Var, this.f, a(j));
                            return true;
                        }
                    } else {
                        return false;
                    }
                }
            } else {
                if (this.f != null || this.g != null) {
                    k00 k00Var = this.q;
                    if (k00Var != null) {
                        ul.r(k00Var);
                        this.q = null;
                    }
                    if (!this.l) {
                        Sensor sensor3 = this.g;
                        if (sensor3 != null) {
                            sensorManager.unregisterListener(xs0Var, sensor3);
                        }
                        Sensor sensor4 = this.f;
                        if (sensor4 != null) {
                            sensorManager.unregisterListener(xs0Var, sensor4);
                        }
                    }
                    this.g = null;
                    this.f = null;
                }
                if (this.i == null) {
                    Sensor defaultSensor2 = sensorManager.getDefaultSensor(15);
                    this.i = defaultSensor2;
                    if (defaultSensor2 == null) {
                        return false;
                    }
                    this.j = j;
                    if (!this.l) {
                        sensorManager.registerListener(zs0Var, defaultSensor2, a(j));
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean f() {
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            return false;
        }
        Sensor sensor = this.b;
        if (sensor == null) {
            return true;
        }
        if (!this.l) {
            sensorManager.unregisterListener(this.n, sensor);
        }
        k00 k00Var = this.m;
        if (k00Var != null) {
            ul.r(k00Var);
            this.m = null;
        }
        this.b = null;
        return true;
    }

    public final boolean g() {
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            return false;
        }
        Sensor sensor = this.d;
        if (sensor == null) {
            return true;
        }
        if (!this.l) {
            sensorManager.unregisterListener(this.p, sensor);
        }
        k00 k00Var = this.o;
        if (k00Var != null) {
            ul.r(k00Var);
            this.o = null;
        }
        this.d = null;
        return true;
    }

    public final boolean h() {
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            return false;
        }
        Sensor sensor = this.g;
        if (sensor == null && this.f == null && this.i == null) {
            return true;
        }
        if (!this.l) {
            xs0 xs0Var = this.r;
            if (sensor != null) {
                sensorManager.unregisterListener(xs0Var, sensor);
            }
            Sensor sensor2 = this.f;
            if (sensor2 != null) {
                sensorManager.unregisterListener(xs0Var, sensor2);
            }
            Sensor sensor3 = this.i;
            if (sensor3 != null) {
                sensorManager.unregisterListener(this.t, sensor3);
            }
        }
        k00 k00Var = this.q;
        if (k00Var != null) {
            ul.r(k00Var);
            this.q = null;
        }
        ys0 ys0Var = this.s;
        if (ys0Var != null) {
            ul.r(ys0Var);
            this.s = null;
        }
        this.g = null;
        this.f = null;
        this.i = null;
        return true;
    }
}
