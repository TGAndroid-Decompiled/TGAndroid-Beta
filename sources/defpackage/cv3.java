package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.os.PowerManager;
import org.telegram.messenger.a;
public final class cv3 implements SensorEventListener {
    public byte H;
    public int I;
    public int J;
    public long K;
    public boolean M;
    public boolean N;
    public float P;
    public final SensorManager a;
    public final AudioManager b;
    public final Sensor c;
    public final Sensor d;
    public final Sensor e;
    public final Sensor f;
    public final PowerManager.WakeLock h;
    public boolean n;
    public boolean r;
    public bof s;
    public boolean w;
    public long x;
    public int y;
    public long L = 0;
    public float O = -100.0f;
    public final float[] Q = new float[3];
    public final float[] R = new float[3];
    public final float[] S = new float[3];

    public cv3() {
        SensorManager sensorManager = (SensorManager) a.b.getSystemService("sensor");
        this.a = sensorManager;
        this.c = sensorManager.getDefaultSensor(8);
        Sensor defaultSensor = sensorManager.getDefaultSensor(10);
        this.e = defaultSensor;
        Sensor defaultSensor2 = sensorManager.getDefaultSensor(9);
        this.f = defaultSensor2;
        if (defaultSensor == null || defaultSensor2 == null) {
            if (n21.a) {
                qe4.b("gravity or linear sensor not found");
            }
            this.d = sensorManager.getDefaultSensor(1);
            this.e = null;
            this.f = null;
        }
        this.h = ((PowerManager) a.b.getSystemService("power")).newWakeLock(32, "telegram:proximity_lock2");
        this.b = (AudioManager) a.b.getSystemService("audio");
    }

    public final void a() {
        int i;
        bof bofVar = this.s;
        if (bofVar == null) {
            return;
        }
        if (this.r) {
            i = 0;
        } else {
            i = 3;
        }
        bofVar.w0(i);
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv3.onSensorChanged(android.hardware.SensorEvent):void");
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
