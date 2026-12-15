package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class st6 implements Runnable {
    public final byte a;
    public final MediaController b;

    public st6(MediaController mediaController, byte b) {
        this.a = b;
        this.b = mediaController;
    }

    @Override
    public final void run() {
        byte b = this.a;
        MediaController mediaController = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                    mediaController.q0 = ij7.e1().getFloat("playbackSpeed", 1.0f);
                    mediaController.r0 = ij7.e1().getFloat("musicPlaybackSpeed", 1.0f);
                    mediaController.s0 = ij7.e1().getFloat("fastPlaybackSpeed", 1.8f);
                    mediaController.t0 = ij7.e1().getFloat("fastMusicPlaybackSpeed", 1.8f);
                    SensorManager sensorManager = (SensorManager) a.b.getSystemService("sensor");
                    mediaController.c = sensorManager;
                    mediaController.h = sensorManager.getDefaultSensor(10);
                    Sensor defaultSensor = mediaController.c.getDefaultSensor(9);
                    mediaController.n = defaultSensor;
                    if (mediaController.h == null || defaultSensor == null) {
                        if (o21.a) {
                            zf4.b("gravity or linear sensor not found");
                        }
                        mediaController.f = mediaController.c.getDefaultSensor(1);
                        mediaController.h = null;
                        mediaController.n = null;
                    }
                    mediaController.e = mediaController.c.getDefaultSensor(8);
                    mediaController.d = ((PowerManager) a.b.getSystemService("power")).newWakeLock(32, "telegram:proximity_lock");
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                try {
                    cu6 cu6Var = new cu6(mediaController);
                    TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                    if (telephonyManager != null) {
                        telephonyManager.listen(cu6Var, 32);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                for (int i = 0; i < 4; i++) {
                    ov7.f(i).a(mediaController, 145);
                    ov7.f(i).a(mediaController, 138);
                    ov7.f(i).a(mediaController, 1);
                    ov7.f(i).a(mediaController, 7);
                    ov7.f(i).a(mediaController, 44);
                    ov7.f(i).a(mediaController, 76);
                    ov7.f(i).a(mediaController, 35);
                    ov7.f(i).a(mediaController, 249);
                    ov7.e().a(mediaController, 290);
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.J1;
                Sensor sensor = mediaController.h;
                if (sensor != null) {
                    mediaController.c.unregisterListener(mediaController, sensor);
                }
                Sensor sensor2 = mediaController.n;
                if (sensor2 != null) {
                    mediaController.c.unregisterListener(mediaController, sensor2);
                }
                Sensor sensor3 = mediaController.f;
                if (sensor3 != null) {
                    mediaController.c.unregisterListener(mediaController, sensor3);
                }
                mediaController.c.unregisterListener(mediaController, mediaController.e);
                return;
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.J1;
                Sensor sensor4 = mediaController.n;
                if (sensor4 != null) {
                    mediaController.c.registerListener(mediaController, sensor4, 30000);
                }
                Sensor sensor5 = mediaController.h;
                if (sensor5 != null) {
                    mediaController.c.registerListener(mediaController, sensor5, 30000);
                }
                Sensor sensor6 = mediaController.f;
                if (sensor6 != null) {
                    mediaController.c.registerListener(mediaController, sensor6, 30000);
                }
                mediaController.c.registerListener(mediaController, mediaController.e, 3);
                return;
        }
    }
}
